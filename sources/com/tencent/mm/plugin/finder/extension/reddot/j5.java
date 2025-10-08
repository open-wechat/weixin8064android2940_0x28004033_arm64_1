package com.tencent.mm.plugin.finder.extension.reddot;

import android.widget.LinearLayout;

/* loaded from: classes9.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r5 f99811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(r5 r5Var) {
        super(0);
        this.f99811d = r5Var;
    }

    @Override // di5.a
    public Object invoke() {
        r5 r5Var = this.f99811d;
        if (r5Var.f100054e) {
            r5Var.e(false);
            LinearLayout linearLayout = r5Var.f100056g;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            r5Var.f100056g = null;
        }
        return oh5.f0.f319900a;
    }
}
