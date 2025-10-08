package sb2;

import android.content.Context;
import android.content.res.Resources;
import java.util.List;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354446f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354447g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354448h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f354449i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f354450m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ f0 f354451n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Context context, String str, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.h0 h0Var3, List list, List list2, f0 f0Var) {
        super(0);
        this.f354444d = context;
        this.f354445e = str;
        this.f354446f = h0Var;
        this.f354447g = h0Var2;
        this.f354448h = h0Var3;
        this.f354449i = list;
        this.f354450m = list2;
        this.f354451n = f0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = this.f354445e + this.f354446f.f292782d + ' ' + ((String) this.f354447g.f292782d) + ' ' + ((String) this.f354448h.f292782d);
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f354444d, str));
        f0.C(this.f354451n, d0Var, this.f354449i, this.f354450m);
        return d0Var;
    }
}
