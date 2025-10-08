package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import wq4.gk1;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class s10 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f113098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f113099e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ok1 f113100f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gk1 f113101g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f113102h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s10(k20 k20Var, int i16, ok1 ok1Var, gk1 gk1Var, String str) {
        super(2);
        this.f113098d = k20Var;
        this.f113099e = i16;
        this.f113100f = ok1Var;
        this.f113101g = gk1Var;
        this.f113102h = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String string = (String) obj2;
        k20 k20Var = this.f113098d;
        if (zBooleanValue) {
            k20Var.o(this.f113099e, this.f113100f, this.f113101g, this.f113102h);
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
