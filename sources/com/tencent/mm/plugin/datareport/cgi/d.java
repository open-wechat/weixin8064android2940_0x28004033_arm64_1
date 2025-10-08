package com.tencent.mm.plugin.datareport.cgi;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.rtmp.TXLiveConstants;
import rd5.t0;

/* loaded from: classes12.dex */
public class d implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f91273d;

    public d(g gVar) {
        this.f91273d = gVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message != null && message.what == 1) {
            ((t0) t0.f344539d).h(new c(this), "WAIT_TO_REQ_Thread");
            return false;
        }
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof String) {
                this.f91273d.c((String) obj, "Time_out");
                ql3.f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 5);
            }
        }
        return false;
    }
}
