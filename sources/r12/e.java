package r12;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import ma5.g;
import org.json.JSONObject;
import qp2.j;
import wq4.ic2;
import wq4.jt2;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class e extends j {

    /* renamed from: t */
    public final String f341480t;

    /* renamed from: u */
    public final JSONObject f341481u;

    public e(int i16) {
        super(null, null, 3, null);
        String str = "Cgi.FinderNewUserPrepare#" + i16 + '@' + hashCode();
        this.f341480t = str;
        l lVar = new l();
        jt2 jt2Var = new jt2();
        jt2Var.set(1, Integer.valueOf(i16));
        jt2Var.set(2, i4.f235504a.a(7289));
        lVar.f66574a = jt2Var;
        ic2 ic2Var = new ic2();
        ic2Var.set(0, new kd());
        kd kdVar = (kd) ic2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ic2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findernewuserprepare";
        lVar.f66577d = 7289;
        k(lVar.a());
        m2.j(str, "[CgiFinderNewUserPrepare] created...", null);
        this.f341481u = new JSONObject();
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f341481u;
    }

    @Override // qp2.j, com.tencent.mm.modelbase.i
    public g j() {
        m2.j(this.f341480t, "[run]...", null);
        return super.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0214  */
    @Override // qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r19, int r20, java.lang.String r21, com.tencent.mm.protobuf.f r22, com.tencent.mm.modelbase.n1 r23) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r12.e.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}
