package sb2;

import android.content.Context;
import android.content.res.Resources;
import java.util.List;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354425e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354426f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f354427g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354428h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354429i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f354430m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f354431n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f0 f354432o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, String str, kotlin.jvm.internal.h0 h0Var, String str2, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.h0 h0Var3, List list, List list2, f0 f0Var) {
        super(0);
        this.f354424d = context;
        this.f354425e = str;
        this.f354426f = h0Var;
        this.f354427g = str2;
        this.f354428h = h0Var2;
        this.f354429i = h0Var3;
        this.f354430m = list;
        this.f354431n = list2;
        this.f354432o = f0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = this.f354425e + ((String) this.f354426f.f292782d) + ' ' + this.f354427g + ((String) this.f354428h.f292782d) + ' ' + ((String) this.f354429i.f292782d);
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f354424d, str));
        f0.C(this.f354432o, d0Var, this.f354430m, this.f354431n);
        return d0Var;
    }
}
