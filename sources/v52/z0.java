package v52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.m11;
import wq4.zg0;

/* loaded from: classes9.dex */
public final class z0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zb5.d0 f378760a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f378761b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f378762c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f378763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zg0 f378764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f378765f;

    public z0(zb5.d0 d0Var, Context context, f1 f1Var, Intent intent, zg0 zg0Var, Intent intent2) {
        this.f378760a = d0Var;
        this.f378761b = context;
        this.f378762c = f1Var;
        this.f378763d = intent;
        this.f378764e = zg0Var;
        this.f378765f = intent2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        zb5.d0 d0Var = this.f378760a;
        if (d0Var != null) {
            kotlin.jvm.internal.o.d(fVar);
            d0Var.d(fVar);
        }
        m11 m11Var = (m11) fVar.f66523d;
        ah0.v.V(new y0(m11Var != null ? (FinderObject) m11Var.getCustom(1) : null, ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode(), this.f378761b, this.f378762c, this.f378763d, this.f378764e, this.f378765f, this.f378760a, fVar));
        return oh5.f0.f319900a;
    }
}
