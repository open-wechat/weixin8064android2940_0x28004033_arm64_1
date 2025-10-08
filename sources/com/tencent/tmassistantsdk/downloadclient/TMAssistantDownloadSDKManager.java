package com.tencent.tmassistantsdk.downloadclient;

import android.content.Context;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class TMAssistantDownloadSDKManager {
    protected static TMAssistantDownloadSDKManager mInstance;
    protected Context mContext;
    protected static ArrayList<TMAssistantDownloadSDKClient> mSDKClientList = new ArrayList<>();
    protected static TMAssistantDownloadSDKSettingClient mSDKSettingClient = null;
    protected static ArrayList<TMAssistantDownloadOpenSDKClient> mOpenSDKClientList = new ArrayList<>();

    public TMAssistantDownloadSDKManager(Context context) {
        this.mContext = context;
    }

    public static String about() {
        return "TMAssistantDownloadSDKManager_2014_03_04_17_55_release_25406";
    }

    public static synchronized void closeAllService(Context context) {
        TMLog.i("TMAssistantDownloadSDKManager", "closeAllService method!");
        if (mInstance == null) {
            TMLog.i("TMAssistantDownloadSDKManager", "manager minstance == null");
            return;
        }
        ArrayList<TMAssistantDownloadSDKClient> arrayList = mSDKClientList;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<TMAssistantDownloadSDKClient> it = mSDKClientList.iterator();
            while (it.hasNext()) {
                TMAssistantDownloadSDKClient next = it.next();
                if (next != null) {
                    next.unInitTMAssistantDownloadSDK();
                }
            }
            mSDKClientList.clear();
        }
        TMAssistantDownloadSDKSettingClient tMAssistantDownloadSDKSettingClient = mSDKSettingClient;
        if (tMAssistantDownloadSDKSettingClient != null) {
            tMAssistantDownloadSDKSettingClient.unInitTMAssistantDownloadSDK();
            mSDKSettingClient = null;
        }
        mInstance = null;
    }

    public static synchronized TMAssistantDownloadSDKManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new TMAssistantDownloadSDKManager(context);
        }
        return mInstance;
    }

    public synchronized TMAssistantDownloadOpenSDKClient getDownloadOpenSDKClient(String str) {
        Iterator<TMAssistantDownloadOpenSDKClient> it = mOpenSDKClientList.iterator();
        while (it.hasNext()) {
            TMAssistantDownloadOpenSDKClient next = it.next();
            if (next.mClientKey.equals(str)) {
                return next;
            }
        }
        TMAssistantDownloadOpenSDKClient tMAssistantDownloadOpenSDKClient = new TMAssistantDownloadOpenSDKClient(this.mContext, str, "com.tencent.android.qqdownloader.SDKService");
        if (!tMAssistantDownloadOpenSDKClient.initTMAssistantDownloadSDK()) {
            return null;
        }
        mOpenSDKClientList.add(tMAssistantDownloadOpenSDKClient);
        return tMAssistantDownloadOpenSDKClient;
    }

    public synchronized TMAssistantDownloadSDKClient getDownloadSDKClient(String str) {
        if (str != null) {
            if (str.length() > 0) {
                Iterator<TMAssistantDownloadSDKClient> it = mSDKClientList.iterator();
                while (it.hasNext()) {
                    TMAssistantDownloadSDKClient next = it.next();
                    if (next.mClientKey.equals(str)) {
                        return next;
                    }
                }
                TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient = new TMAssistantDownloadSDKClient(this.mContext, str);
                tMAssistantDownloadSDKClient.initTMAssistantDownloadSDK();
                mSDKClientList.add(tMAssistantDownloadSDKClient);
                return tMAssistantDownloadSDKClient;
            }
        }
        return null;
    }

    public synchronized TMAssistantDownloadSDKSettingClient getDownloadSDKSettingClient() {
        if (mSDKSettingClient == null) {
            TMAssistantDownloadSDKSettingClient tMAssistantDownloadSDKSettingClient = new TMAssistantDownloadSDKSettingClient(this.mContext, "TMAssistantDownloadSDKManager");
            mSDKSettingClient = tMAssistantDownloadSDKSettingClient;
            tMAssistantDownloadSDKSettingClient.initTMAssistantDownloadSDK();
        }
        return mSDKSettingClient;
    }

    public synchronized boolean releaseDownloadSDKClient(String str) {
        Iterator<TMAssistantDownloadSDKClient> it = mSDKClientList.iterator();
        while (it.hasNext()) {
            TMAssistantDownloadSDKClient next = it.next();
            if (next != null && next.mClientKey.equals(str)) {
                next.unInitTMAssistantDownloadSDK();
                it.remove();
                return true;
            }
        }
        TMAssistantDownloadSDKSettingClient tMAssistantDownloadSDKSettingClient = mSDKSettingClient;
        if (tMAssistantDownloadSDKSettingClient == null || !tMAssistantDownloadSDKSettingClient.mClientKey.equals(str)) {
            return false;
        }
        mSDKSettingClient.unInitTMAssistantDownloadSDK();
        mSDKSettingClient = null;
        return true;
    }
}
