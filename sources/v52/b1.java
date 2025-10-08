package v52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.m11;

/* loaded from: classes9.dex */
public final class b1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zb5.d0 f378406a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f378407b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f378408c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f378409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f378410e;

    public b1(zb5.d0 d0Var, Context context, f1 f1Var, Intent intent, Object obj) {
        this.f378406a = d0Var;
        this.f378407b = context;
        this.f378408c = f1Var;
        this.f378409d = intent;
        this.f378410e = obj;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        zb5.d0 d0Var = this.f378406a;
        if (d0Var != null) {
            kotlin.jvm.internal.o.d(fVar);
            d0Var.d(fVar);
        }
        m11 m11Var = (m11) fVar.f66523d;
        ah0.v.V(new a1(m11Var != null ? (FinderObject) m11Var.getCustom(1) : null, ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode(), this.f378407b, this.f378408c, this.f378409d, this.f378410e, this.f378406a, fVar));
        return oh5.f0.f319900a;
    }
}
