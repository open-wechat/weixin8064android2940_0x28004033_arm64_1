package wd2;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public final class r2 implements com.tencent.mm.ui.widget.picker.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f391054a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ oh5.o f391055b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x3 f391056c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f391057d;

    public r2(com.tencent.mm.ui.widget.picker.b0 b0Var, oh5.o oVar, x3 x3Var, kotlin.jvm.internal.g0 g0Var) {
        this.f391054a = b0Var;
        this.f391055b = oVar;
        this.f391056c = x3Var;
        this.f391057d = g0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.y
    public final void a(boolean z16, Object obj, Object obj2, Object obj3) {
        x3 x3Var = this.f391056c;
        oh5.o oVar = this.f391055b;
        this.f391054a.d();
        if (z16) {
            try {
                List list = (List) oVar.f319915d;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.CharSequence");
                int iA0 = ph5.n0.a0(list, (CharSequence) obj);
                Object obj4 = ((ArrayList) oVar.f319916e).get(iA0);
                kotlin.jvm.internal.o.f(obj4, "get(...)");
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.CharSequence");
                int iIndexOf = ((List) obj4).indexOf((CharSequence) obj2);
                Object obj5 = ((ArrayList) oVar.f319917f).get(iIndexOf);
                kotlin.jvm.internal.o.f(obj5, "get(...)");
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.CharSequence");
                int iIndexOf2 = ((List) obj5).indexOf((CharSequence) obj3);
                x3 x3Var2 = this.f391056c;
                if (x3Var2.f391186z1 == null) {
                    x3.f4(x3Var2, iA0, iIndexOf, iIndexOf2, null, null, 24, null);
                } else {
                    x3Var2.e4(iA0, iIndexOf, iIndexOf2, this.f391055b, new Date(this.f391057d.f292780d));
                    x3Var.f391157j2 = true;
                    x3Var.C3();
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.j(x3Var.f391145d, th6.getMessage(), null);
            }
        }
    }
}
