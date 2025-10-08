package com.tencent.mm.plugin.game.ui.message;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes4.dex */
public class a0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f133069d;

    public a0(b0 b0Var) {
        this.f133069d = b0Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        String str2;
        yt2.b0 b0Var = (yt2.b0) oVar.f66621b.f66604a;
        if (b0Var == null) {
            m2.e("MicroMsg.InteractiveMsgMRecycleView", "cgi \u8fd4\u56de\u9519\u8bef", null);
            return 0;
        }
        yt2.a0 a0Var = b0Var.f439359d;
        if (a0Var != null && (str2 = a0Var.f439357e) != null && !"".equals(str2)) {
            u7.g(this.f133069d.f133083e.Y1, b0Var.f439359d.f439357e);
        }
        return 0;
    }
}
