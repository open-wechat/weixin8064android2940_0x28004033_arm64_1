package com.tencent.mm.modelstat;

import com.tencent.mm.autogen.events.SendOutMsgEvent;
import com.tencent.mm.storage.i8;
import dl.qt;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f67347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f67348e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f67349f;

    public d(h hVar, i8 i8Var, int i16) {
        this.f67349f = hVar;
        this.f67347d = i8Var;
        this.f67348e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f67349f;
        hVar.getClass();
        SendOutMsgEvent sendOutMsgEvent = new SendOutMsgEvent();
        qt qtVar = sendOutMsgEvent.f52098g;
        i8 i8Var = this.f67347d;
        qtVar.f213949a = i8Var;
        sendOutMsgEvent.e();
        if (hVar.b()) {
            hVar.c(i8Var, g.send, this.f67348e);
        }
    }
}
