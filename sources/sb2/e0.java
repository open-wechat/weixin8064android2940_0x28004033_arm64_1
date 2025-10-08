package sb2;

import android.content.Context;
import android.content.res.Resources;
import java.util.List;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354469f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f354470g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354471h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354472i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f354473m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f354474n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f0 f354475o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context, String str, kotlin.jvm.internal.h0 h0Var, String str2, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.h0 h0Var3, List list, List list2, f0 f0Var) {
        super(0);
        this.f354467d = context;
        this.f354468e = str;
        this.f354469f = h0Var;
        this.f354470g = str2;
        this.f354471h = h0Var2;
        this.f354472i = h0Var3;
        this.f354473m = list;
        this.f354474n = list2;
        this.f354475o = f0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = this.f354468e + this.f354469f.f292782d + ' ' + this.f354470g + ((String) this.f354471h.f292782d) + ' ' + ((String) this.f354472i.f292782d);
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f354467d, str));
        f0.C(this.f354475o, d0Var, this.f354473m, this.f354474n);
        return d0Var;
    }
}
