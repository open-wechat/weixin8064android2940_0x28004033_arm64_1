package v52;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.qa;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f378391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f378392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f378393f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f378394g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f378395h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f378396i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ zb5.d0 f378397m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f378398n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(FinderObject finderObject, boolean z16, Context context, f1 f1Var, Intent intent, Object obj, zb5.d0 d0Var, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f378391d = finderObject;
        this.f378392e = z16;
        this.f378393f = context;
        this.f378394g = f1Var;
        this.f378395h = intent;
        this.f378396i = obj;
        this.f378397m = d0Var;
        this.f378398n = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        zb5.d0 d0Var = this.f378397m;
        f1 f1Var = this.f378394g;
        FinderObject finderObject = this.f378391d;
        if (finderObject != null) {
            boolean z16 = this.f378392e;
            Context context = this.f378393f;
            if (!z16 || !ed2.h.f220512a.c(context, finderObject)) {
                String username = finderObject.getUsername();
                if ((username == null || username.length() == 0) || !kotlin.jvm.internal.o.b(finderObject.getUsername(), np2.c.e(context))) {
                    com.tencent.mm.sdk.platformtools.m2.j(f1Var.f378465d, "enterLiveC2 visitor", null);
                    fk2.e5 e5Var = new fk2.e5();
                    e5Var.f230299a = System.currentTimeMillis();
                    e5Var.f230304f = false;
                    fk2.f5.f230326b = e5Var;
                    fk2.k1.f230397d = null;
                    fk2.k1.f230395b = 0L;
                    fk2.k1.f230396c = 0L;
                    fk2.k1.f230398e = false;
                    fk2.k1.f230400g = true;
                    fk2.j1 j1Var = new fk2.j1();
                    j1Var.f230373a = SystemClock.elapsedRealtime();
                    fk2.k1.f230397d = j1Var;
                    fk2.k1.f230395b = 1L;
                    fk2.k1.f230396c = 1L;
                    j1Var.f230374b = 0L;
                    j1Var.f230375c = 0L;
                    j1Var.f230376d = 0L;
                    j1Var.f230377e = 0L;
                    j1Var.f230378f = 0L;
                    qb2.k4 k4Var = (qb2.k4) this.f378396i;
                    k4Var.f334541g = 0;
                    k4Var.f334559y = finderObject.getId();
                    k4Var.f334544j.clear();
                    k4Var.f334544j.add(md2.g.b(md2.g.f304041a, this.f378391d, 0, false, 6, null));
                    bv4.m mVarC = bv4.n0.c(qa.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    int iP2 = qa.p2((qa) mVarC, this.f378393f, k4Var, "", "", this.f378395h, false, null, 64, null);
                    if (iP2 == 0) {
                        if (d0Var != null) {
                            d0Var.a();
                        }
                    } else if (d0Var != null) {
                        d0Var.onFailed(iP2);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(f1Var.f378465d, "enterLiveC2 anchor", null);
                    s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                    Intent intent = this.f378395h;
                    Context context2 = this.f378393f;
                    long id6 = finderObject.getId();
                    jp1 liveInfo = finderObject.getLiveInfo();
                    Long lValueOf = Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L);
                    String objectNonceId = finderObject.getObjectNonceId();
                    if (objectNonceId == null) {
                        objectNonceId = "";
                    }
                    ((com.tencent.mm.feature.finder.live.v4) x0Var).Ta(intent, context2, id6, lValueOf, objectNonceId, "", "", finderObject.getSessionBuffer(), "");
                }
            }
        } else {
            String str = f1Var.f378465d;
            StringBuilder sb6 = new StringBuilder("enterLiveC2 error ");
            com.tencent.mm.modelbase.f fVar = this.f378398n;
            sb6.append(fVar.f66520a);
            sb6.append(", ");
            sb6.append(fVar.f66521b);
            com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
            if (d0Var != null) {
                d0Var.onFailed(-1);
            }
        }
        return oh5.f0.f319900a;
    }
}
