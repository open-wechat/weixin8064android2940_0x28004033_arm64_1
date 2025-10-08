package pa0;

import gf5.qz;
import gf5.sz;
import vj.ca;
import vj.da;
import vj.v9;

/* loaded from: classes2.dex */
public final class w1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f326092a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ca f326093b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ da f326094c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qz f326095d;

    public w1(f2 f2Var, ca caVar, da daVar, qz qzVar) {
        this.f326092a = f2Var;
        this.f326093b = caVar;
        this.f326094c = daVar;
        this.f326095d = qzVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str;
        sz szVar;
        v9 v9Var;
        byte[] bArr;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        str = "";
        if (fVar == null || (v9Var = (v9) fVar.f66523d) == null || (bArr = v9Var.f383318d) == null) {
            szVar = null;
        } else {
            szVar = new sz();
            szVar.parseFrom(bArr);
            str = szVar.f244439g[4] ? szVar.f244438f : "";
            kotlin.jvm.internal.o.f(str, "getBgmListenId(...)");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCommonService", "likeMusic callback, errType:" + fVar.f66520a + ", errCode:" + fVar.f66521b + " listenId:" + str, null);
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        qz qzVar = this.f326095d;
        da daVar = this.f326094c;
        if (i16 == 0 && fVar.f66521b == 0) {
            this.f326092a.getClass();
            ca caVar = this.f326093b;
            if (caVar.f382988c) {
                zs4.b.g(new e2(caVar));
            }
            if (daVar == null) {
                return null;
            }
            daVar.a(str, qzVar, true, szVar);
        } else {
            if (daVar == null) {
                return null;
            }
            daVar.a(str, qzVar, false, szVar);
        }
        return f0Var;
    }
}
