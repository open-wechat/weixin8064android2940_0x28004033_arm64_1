package eq3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class s extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f223177e = {ht4.l0.getCreateSQLs(r.f223174y0, "shakeitem1")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f223178d;

    public s(ht4.i0 i0Var) {
        super(i0Var, r.f223174y0, "shakeitem1", null);
        this.f223178d = i0Var;
        i0Var.i("shakeitem1", "DROP INDEX IF EXISTS shakeItemUsernameIndex ");
        i0Var.i("shakeitem1", "CREATE INDEX IF NOT EXISTS shakeItemNewUsernameIndex ON shakeitem1 ( username )");
    }

    public int G0(int i16) {
        int iDelete = this.f223178d.delete("shakeitem1", "shakeItemID=?", new String[]{"" + i16});
        doNotify();
        m2.j("MicroMsg.NewShakeItemStorage", "delById id:" + i16 + " result:" + iDelete, null);
        return iDelete;
    }

    public int O0(String str) {
        int iDelete = this.f223178d.delete("shakeitem1", "(username=?)", new String[]{"" + str});
        if (iDelete > 0) {
            doNotify();
        }
        m2.j("MicroMsg.NewShakeItemStorage", "delByusername:" + str + " result:" + iDelete, null);
        return iDelete;
    }

    public boolean R0(r rVar, boolean z16) {
        if (rVar == null) {
            return false;
        }
        if (!z16 && !x8.K0(rVar.field_username)) {
            O0(rVar.field_username);
        }
        rVar.f223175p0 = -1;
        return super.insert(rVar);
    }

    public void S0() {
        m2.j("MicroMsg.NewShakeItemStorage", "setAllOld", null);
        r rVar = new r();
        rVar.field_insertBatch = 0;
        rVar.f223175p0 = 1024;
        if (-1 != this.f223178d.e("shakeitem1", rVar.convertTo(), "insertBatch!=?", new String[]{"0"})) {
            doNotify();
        }
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        return R0((r) f0Var, false);
    }

    public boolean x0(int i16) {
        boolean zI;
        ht4.i0 i0Var = this.f223178d;
        if (i16 == 0) {
            zI = i0Var.i("shakeitem1", "delete from shakeitem1 where type = " + i16 + " or type is null");
        } else {
            zI = i0Var.i("shakeitem1", "delete from shakeitem1 where type = " + i16);
        }
        doNotify();
        return zI;
    }
}
