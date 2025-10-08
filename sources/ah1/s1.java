package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.kd;

/* loaded from: classes2.dex */
public final class s1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f3474a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3475b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f3476c;

    public s1(t1 t1Var, long j16, kotlin.jvm.internal.f0 f0Var) {
        this.f3474a = t1Var;
        this.f3475b = j16;
        this.f3476c = f0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        ug1.r rVar = (ug1.r) fVar.f66523d;
        kd kdVar = new kd();
        kdVar.f403044d = fVar.f66521b;
        rVar.setBaseResponse(kdVar);
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
        LinkedList linkedList = ((ug1.r) fVar.f66523d).f372814d;
        if (linkedList.size() <= 0 || this.f3476c.f292775d == 2) {
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "afterUpdate: size=" + linkedList.size(), null);
        } else {
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "afterUpdate: size=" + linkedList.size() + ", pkgId=" + ((ug1.m) linkedList.getFirst()).f372800d + ", version=" + ((ug1.m) linkedList.getFirst()).f372801e, null);
        }
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3474a.f3487a;
        if (i0Var == null) {
            return null;
        }
        i0Var.G(this.f3475b, ((ug1.r) fVar.f66523d).toByteArray());
        return oh5.f0.f319900a;
    }
}
