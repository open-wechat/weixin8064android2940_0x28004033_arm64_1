package com.tencent.midas.control;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.tencent.midas.comm.APLog;

/* loaded from: classes15.dex */
public class APCallBackResultReceiver extends ResultReceiver {
    private Receiver mReceiver;

    public interface Receiver {
        void onReceiveResult(int i16, Bundle bundle);
    }

    public APCallBackResultReceiver(Handler handler) {
        super(handler);
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) {
        APLog.i("APCallBackResultReceiver", "onReceiveResult resultCode:" + i16 + " mReceiver:" + this.mReceiver);
        Receiver receiver = this.mReceiver;
        if (receiver != null) {
            receiver.onReceiveResult(i16, bundle);
        }
    }

    public void setReceiver(Receiver receiver) {
        this.mReceiver = receiver;
    }
}
