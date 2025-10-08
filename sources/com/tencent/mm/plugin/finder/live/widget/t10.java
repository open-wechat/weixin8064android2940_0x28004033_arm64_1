package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class t10 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f113178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ok1 f113179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t10(k20 k20Var, ok1 ok1Var) {
        super(2);
        this.f113178d = k20Var;
        this.f113179e = ok1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String string = (String) obj2;
        k20 k20Var = this.f113178d;
        if (zBooleanValue) {
            k20Var.p(this.f113179e);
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
        return oh5.f0.f319900a;
    }
}
