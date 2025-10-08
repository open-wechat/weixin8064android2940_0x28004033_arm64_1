package com.tencent.tmassistantsdk.downloadservice;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class NetworkMonitorReceiver extends BroadcastReceiver {
    protected static final int MSG_DELAY_TIME = 3500;
    protected static final int MSG_resumeDownloadTime = 67;
    protected static final String TAG = "NetworkMonitorReceiver";
    protected static NetworkMonitorReceiver mInstance;
    protected boolean isRegisterReceiver = false;
    protected final q3 mNetworkChangedHandler = new q3() { // from class: com.tencent.tmassistantsdk.downloadservice.NetworkMonitorReceiver.1
        @Override // com.tencent.mm.sdk.platformtools.q3
        public void handleMessage(Message message) {
            if (message.what != 67) {
                return;
            }
            NetworkMonitorReceiver.this.notifyNetworkChanged();
        }
    };
    ArrayList<INetworkChangedObserver> mObs = new ArrayList<>();

    public interface INetworkChangedObserver {
        void onNetworkChanged();
    }

    public static synchronized NetworkMonitorReceiver getInstance() {
        if (mInstance == null) {
            mInstance = new NetworkMonitorReceiver();
        }
        return mInstance;
    }

    public void addNetworkChangedObserver(INetworkChangedObserver iNetworkChangedObserver) {
        if (this.mObs.contains(iNetworkChangedObserver) || iNetworkChangedObserver == null) {
            return;
        }
        this.mObs.add(iNetworkChangedObserver);
    }

    public void notifyNetworkChanged() {
        Iterator<INetworkChangedObserver> it = this.mObs.iterator();
        while (it.hasNext()) {
            it.next().onNetworkChanged();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        TMLog.i(TAG, "network changed!");
        this.mNetworkChangedHandler.removeMessages(67);
        Message messageObtain = Message.obtain();
        messageObtain.what = 67;
        this.mNetworkChangedHandler.sendMessageDelayed(messageObtain, 3500L);
    }

    public void registerReceiver() {
        Context context = GlobalUtil.getInstance().getContext();
        if (context == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            context.registerReceiver(this, intentFilter);
            this.isRegisterReceiver = true;
        } catch (Throwable th6) {
            this.isRegisterReceiver = false;
            m2.n(TAG, th6, "", new Object[0]);
        }
    }

    public void removeNetworkChangedObserver(INetworkChangedObserver iNetworkChangedObserver) {
        if (iNetworkChangedObserver != null) {
            this.mObs.remove(iNetworkChangedObserver);
        }
    }

    public void unregisterReceiver() {
        Context context;
        if (mInstance == null || (context = GlobalUtil.getInstance().getContext()) == null) {
            return;
        }
        try {
            if (this.isRegisterReceiver) {
                context.unregisterReceiver(this);
                this.isRegisterReceiver = false;
            }
        } catch (Throwable th6) {
            m2.n(TAG, th6, "", new Object[0]);
        }
    }
}
