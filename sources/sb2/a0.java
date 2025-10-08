package sb2;

import android.content.Context;
import android.content.res.Resources;
import java.util.List;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354416e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354417f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354418g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354419h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f354420i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f354421m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ f0 f354422n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context, String str, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.h0 h0Var3, List list, List list2, f0 f0Var) {
        super(0);
        this.f354415d = context;
        this.f354416e = str;
        this.f354417f = h0Var;
        this.f354418g = h0Var2;
        this.f354419h = h0Var3;
        this.f354420i = list;
        this.f354421m = list2;
        this.f354422n = f0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = this.f354416e + ((String) this.f354417f.f292782d) + ' ' + ((String) this.f354418g.f292782d) + ' ' + ((String) this.f354419h.f292782d);
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f354415d, str));
        f0.C(this.f354422n, d0Var, this.f354420i, this.f354421m);
        return d0Var;
    }
}
