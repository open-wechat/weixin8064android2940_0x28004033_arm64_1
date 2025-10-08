package com.tencent.mm.modelstat;

import com.tencent.mm.autogen.events.SendOutMsgEvent;
import com.tencent.mm.storage.i8;
import dl.qt;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f67356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f67357e;

    public e(h hVar, i8 i8Var) {
        this.f67357e = hVar;
        this.f67356d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f67357e;
        hVar.getClass();
        SendOutMsgEvent sendOutMsgEvent = new SendOutMsgEvent();
        qt qtVar = sendOutMsgEvent.f52098g;
        i8 i8Var = this.f67356d;
        qtVar.f213949a = i8Var;
        sendOutMsgEvent.e();
        if (hVar.b()) {
            hVar.c(i8Var, g.send, 0);
        }
    }
}
