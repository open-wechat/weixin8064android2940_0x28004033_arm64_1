package sb2;

import android.content.Context;
import android.content.res.Resources;
import java.util.List;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354456e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354457f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f354458g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354459h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354460i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f354461m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f354462n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f0 f354463o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context, String str, kotlin.jvm.internal.h0 h0Var, String str2, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.h0 h0Var3, List list, List list2, f0 f0Var) {
        super(0);
        this.f354455d = context;
        this.f354456e = str;
        this.f354457f = h0Var;
        this.f354458g = str2;
        this.f354459h = h0Var2;
        this.f354460i = h0Var3;
        this.f354461m = list;
        this.f354462n = list2;
        this.f354463o = f0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = this.f354456e + this.f354457f.f292782d + ' ' + this.f354458g + ((String) this.f354459h.f292782d) + ' ' + ((String) this.f354460i.f292782d);
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f354455d, str));
        f0.C(this.f354463o, d0Var, this.f354461m, this.f354462n);
        return d0Var;
    }
}
