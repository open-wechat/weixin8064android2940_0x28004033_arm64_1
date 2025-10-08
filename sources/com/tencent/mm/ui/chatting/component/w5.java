package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class w5 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188290d;

    public w5(d6 d6Var, com.tencent.mm.storage.i8 i8Var) {
        this.f188290d = i8Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "ChattingUI.expExposeReport";
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.modelstat.b.c(this.f188290d, com.tencent.mm.modelstat.a.Expose);
    }
}
