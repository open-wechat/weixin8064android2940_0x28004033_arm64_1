package fd2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import j11.w0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f227893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f227894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f227895f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u uVar, w0 w0Var, Context context) {
        super(0);
        this.f227893d = uVar;
        this.f227894e = w0Var;
        this.f227895f = context;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f227893d;
        w0 w0Var = this.f227894e;
        uVar.f227913p = w0Var;
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f227895f, w0Var);
        return f0.f319900a;
    }
}
