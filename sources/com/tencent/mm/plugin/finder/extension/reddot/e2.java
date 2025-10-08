package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.ma0;
import com.tencent.mm.plugin.finder.storage.oc0;

/* loaded from: classes9.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f99667d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(f2 f2Var) {
        super(0);
        this.f99667d = f2Var;
    }

    @Override // di5.a
    public Object invoke() {
        f2 f2Var = this.f99667d;
        if (((r4) f2Var.f99697d).f100039p) {
            oc0 oc0Var = oc0.f120146a;
            if (oc0Var.v() || oc0Var.s() || ((Boolean) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u7ea2\u70b9\u9891\u63a7\u4f7f\u7528AI\u9884\u6d4b", iw1.c0.clicfg_finder_reddot_freq_ctrl_use_mode_predict, Boolean.FALSE, false, ma0.f120034d, 8, null)).booleanValue()) {
                return new m42.g1(f2Var);
            }
        }
        return null;
    }
}
