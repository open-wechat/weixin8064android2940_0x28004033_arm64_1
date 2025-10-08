package com.tencent.tmassistantsdk.downloadclient;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.util.TMLog;

/* loaded from: classes11.dex */
public abstract class TMAssistantDownloadSDKClientBase implements ServiceConnection {
    public static final String CONNTECTSTATE_CONNECTING = "CONNECTING";
    public static final String CONNTECTSTATE_FINISH = "FINISH";
    public static final String CONNTECTSTATE_INIT = "INIT";
    protected static final String TAG = "TMAssistantDownloadSDKClient";
    public String mClientKey;
    protected Context mContext;
    protected String mDwonloadServiceName;
    protected String connectState = CONNTECTSTATE_INIT;
    protected IInterface mServiceInterface = null;
    protected IInterface mServiceCallback = null;
    protected final Object mThreadlock = new Object();

    public TMAssistantDownloadSDKClientBase(Context context, String str, String str2) {
        this.mContext = context;
        this.mClientKey = str;
        this.mDwonloadServiceName = str2;
    }

    public abstract Intent getBindServiceIntent();

    public IInterface getServiceInterface() throws Exception {
        Context context = this.mContext;
        if (context != null && context.getMainLooper().getThread().getId() == Thread.currentThread().getId()) {
            throw new Exception("TMAssistantDownloadSDKClient must be called in other Thread(no MainThread)");
        }
        if (this.mServiceInterface == null) {
            initTMAssistantDownloadSDK();
            this.connectState = CONNTECTSTATE_CONNECTING;
            synchronized (this.mThreadlock) {
                this.mThreadlock.wait(10000L);
            }
        }
        IInterface iInterface = this.mServiceInterface;
        if (iInterface != null) {
            return iInterface;
        }
        throw new Exception("TMAssistantDownloadSDKClient ServiceInterface is null");
    }

    public synchronized boolean initTMAssistantDownloadSDK() {
        TMLog.i(TAG, "connectState = " + this.connectState);
        if (this.connectState != CONNTECTSTATE_INIT) {
            return true;
        }
        TMLog.i(TAG, "initTMAssistantDownloadSDK,clientKey:" + this.mClientKey + ",mServiceInterface:" + this.mServiceInterface + ",threadId:" + Thread.currentThread().getId());
        this.connectState = CONNTECTSTATE_INIT;
        if (this.mServiceInterface != null) {
            this.connectState = CONNTECTSTATE_FINISH;
            return true;
        }
        boolean zBindService = false;
        if (this.mContext != null && this.mDwonloadServiceName != null) {
            try {
                zBindService = this.mContext.bindService(getBindServiceIntent(), this, 1);
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
            TMLog.i(TAG, "initTMAssistantDownloadSDK bindResult:" + zBindService);
        }
        return zBindService;
    }

    public abstract void onDownloadSDKServiceInvalid();

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        stubAsInterface(iBinder);
        this.connectState = CONNTECTSTATE_FINISH;
        synchronized (this.mThreadlock) {
            this.mThreadlock.notifyAll();
        }
        TMLog.i(TAG, "onServiceConnected,clientKey:" + this.mClientKey + ",mServiceInterface:" + this.mServiceInterface + ",IBinder:" + iBinder + ",threadId:" + Thread.currentThread().getId());
        try {
            if (this.mServiceInterface == null || this.mServiceCallback == null) {
                return;
            }
            registerServiceCallback();
        } catch (RemoteException e16) {
            TMLog.i(TAG, "onServiceConnected, exception : " + e16.getMessage());
            onDownloadSDKServiceInvalid();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        TMLog.i(TAG, "onServiceDisconnected,clientKey:" + this.mClientKey);
        synchronized (this) {
            this.mServiceInterface = null;
            this.connectState = CONNTECTSTATE_INIT;
            synchronized (this.mThreadlock) {
                this.mThreadlock.notifyAll();
            }
            onDownloadSDKServiceInvalid();
        }
    }

    public abstract void registerServiceCallback();

    public abstract void stubAsInterface(IBinder iBinder);

    public synchronized void unInitTMAssistantDownloadSDK() {
        TMLog.i(TAG, "unInitTMAssistantDownloadSDK,clientKey:" + this.mClientKey + ",mServiceInterface:" + this.mServiceInterface + ",threadId:" + Thread.currentThread().getId());
        if (this.mServiceInterface != null && this.mServiceCallback != null) {
            try {
                unRegisterServiceCallback();
            } catch (RemoteException unused) {
            }
        }
        Context context = this.mContext;
        if (context != null && this.mServiceInterface != null) {
            context.unbindService(this);
        }
        this.mServiceInterface = null;
        this.mServiceCallback = null;
        this.connectState = CONNTECTSTATE_INIT;
    }

    public abstract void unRegisterServiceCallback();
}
