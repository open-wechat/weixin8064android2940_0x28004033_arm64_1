package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class ka implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h21.b5 f187657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ la f187658e;

    public ka(la laVar, h21.b5 b5Var) {
        this.f187658e = laVar;
        this.f187657d = b5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        vu0.a aVarB = vu0.a.b();
        h21.b5 b5Var = this.f187657d;
        String str = b5Var != null ? b5Var.field_smallHeadURL : "";
        la laVar = this.f187658e;
        aVarB.h(str, laVar.f187733a.f187597f, ja.f187594n);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(laVar.f187734b.field_title) || b5Var == null) {
            return;
        }
        laVar.f187733a.f187598g.setText(b5Var.field_nickname);
    }
}
