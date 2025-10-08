package v52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class d1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zb5.d0 f378438a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f1 f378439b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f378440c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f378441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zg0 f378442e;

    public d1(zb5.d0 d0Var, f1 f1Var, Context context, Intent intent, zg0 zg0Var) {
        this.f378438a = d0Var;
        this.f378439b = f1Var;
        this.f378440c = context;
        this.f378441d = intent;
        this.f378442e = zg0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        zb5.d0 d0Var = this.f378438a;
        if (d0Var != null) {
            kotlin.jvm.internal.o.d(fVar);
            d0Var.c(fVar);
        }
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && finderObject != null) {
            ah0.v.V(new c1(this.f378439b, this.f378440c, this.f378441d, finderObject, this.f378442e, this.f378438a));
        } else {
            String str = this.f378439b.f378465d;
            StringBuilder sb6 = new StringBuilder("enterLiveD error ");
            sb6.append(fVar.f66520a);
            sb6.append(", ");
            sb6.append(fVar.f66521b);
            sb6.append(", ");
            sb6.append(finderObject != null ? Integer.valueOf(finderObject.hashCode()) : null);
            com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
