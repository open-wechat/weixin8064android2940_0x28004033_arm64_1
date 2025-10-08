package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes13.dex */
public final class r5 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ y5 f177354a;

    public r5(y5 y5Var) {
        this.f177354a = y5Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        y5 y5Var = this.f177354a;
        y5Var.f177444p0 = false;
        com.tencent.mm.sdk.platformtools.x3.h(new q5(y5Var, oVar));
        if (i16 == 2) {
            vj4.a.c(8);
        } else if (i16 != 0) {
            vj4.a.c(9);
        }
    }
}
