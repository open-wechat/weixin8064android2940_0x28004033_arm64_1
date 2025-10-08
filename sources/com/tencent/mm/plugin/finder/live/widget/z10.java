package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import wq4.gk1;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class z10 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f113745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f113746e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ok1 f113747f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gk1 f113748g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z10(k20 k20Var, int i16, ok1 ok1Var, gk1 gk1Var) {
        super(2);
        this.f113745d = k20Var;
        this.f113746e = i16;
        this.f113747f = ok1Var;
        this.f113748g = gk1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String string = (String) obj2;
        k20 k20Var = this.f113745d;
        if (zBooleanValue) {
            k20Var.C = -1;
            k20Var.o(this.f113746e, this.f113747f, this.f113748g, null);
        } else {
            Context context = k20Var.f112262a.getContext();
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                string = k20Var.f112262a.getContext().getString(R.string.dgq);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            tw4.u7.g(context, string);
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = k20Var.f112276o;
        if (v1Var != null) {
            v1Var.o();
        }
        return oh5.f0.f319900a;
    }
}
