package com.tencent.tmassistantsdk.openSDK.QQDownloader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.util.TMLog;
import rd5.t0;

/* loaded from: classes11.dex */
public class QQDownloaderInstalled extends BroadcastReceiver {
    private static final String TAG = "QQDownloaderInstalled";
    protected static QQDownloaderInstalled mInstance;
    protected boolean isRegisted = false;
    protected IQQDownloaderInstalled mListener = null;

    public interface IQQDownloaderInstalled {
        void onQQDownloaderInstalled(Context context);
    }

    private QQDownloaderInstalled() {
    }

    public static synchronized QQDownloaderInstalled getInstance() {
        if (mInstance == null) {
            mInstance = new QQDownloaderInstalled();
        }
        return mInstance;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        TMLog.i(TAG, "onReceive!");
        ((t0) t0.f344539d).p(new Runnable() { // from class: com.tencent.tmassistantsdk.openSDK.QQDownloader.QQDownloaderInstalled.1
            @Override // java.lang.Runnable
            public void run() {
                IQQDownloaderInstalled iQQDownloaderInstalled = QQDownloaderInstalled.this.mListener;
                if (iQQDownloaderInstalled != null) {
                    iQQDownloaderInstalled.onQQDownloaderInstalled(context);
                }
            }
        });
    }

    public void registeListener(IQQDownloaderInstalled iQQDownloaderInstalled) {
        this.mListener = iQQDownloaderInstalled;
    }

    public void registeReceiver(Context context) {
        if (this.isRegisted) {
            return;
        }
        TMLog.i(TAG, "registeReceiver   context" + context + "  receiver:" + this);
        try {
            this.isRegisted = true;
        } catch (Throwable th6) {
            TMLog.i(TAG, "registeReceiver exception!!!");
            this.isRegisted = false;
            m2.n(TAG, th6, "", new Object[0]);
        }
    }

    public void unRegisteReceiver(Context context) {
        if (context == null || mInstance == null || !this.isRegisted) {
            return;
        }
        TMLog.i(TAG, "realy unRegisteReceiver  context:" + context + "  receiver:" + this);
        try {
            this.isRegisted = false;
        } catch (Throwable th6) {
            TMLog.i(TAG, "unRegisteReceiver exception!!!");
            this.isRegisted = false;
            m2.n(TAG, th6, "", new Object[0]);
        }
    }

    public void unregisteListener() {
        this.mListener = null;
    }
}
