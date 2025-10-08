package sv;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import j11.w0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f359277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f359278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xj.j f359279f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(w0 w0Var, Context context, xj.j jVar) {
        super(1);
        this.f359277d = w0Var;
        this.f359278e = context;
        this.f359279f = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        w0 w0Var = this.f359277d;
        w0Var.f275954c = iIntValue;
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f359278e, w0Var);
        this.f359279f.a(true, "", null);
        return f0.f319900a;
    }
}
