package bu0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class f0 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f17822e = {ht4.l0.getCreateSQLs(a0.f17781x, "BizKF")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f17823d;

    public f0(ht4.i0 i0Var) {
        super(i0Var, a0.f17781x, "BizKF", null);
        this.f17823d = i0Var;
        i0Var.i("BizKF", "CREATE INDEX IF NOT EXISTS BizKFAppIdUsernameIndex ON BizKF ( brandUsername )");
        i0Var.i("BizKF", "CREATE INDEX IF NOT EXISTS BizKFOpenIdIndex ON BizKF ( openId )");
    }

    public a0 G0(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        Cursor cursorK = this.f17823d.k("BizKF", null, "openId=?", new String[]{str}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizKFStorage", "get null with openId:".concat(str), null);
            cursorK.close();
            return null;
        }
        a0 a0Var = new a0();
        a0Var.convertFrom(cursorK);
        cursorK.close();
        return a0Var;
    }

    public a0 O0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorK = this.f17823d.k("BizKF", null, "brandUsername = ? order by kfType desc ", new String[]{str}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            a0 a0Var = new a0();
            a0Var.convertFrom(cursorK);
            cursorK.close();
            return a0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizKFStorage", "get null with brandUsername:" + str, null);
        cursorK.close();
        return null;
    }

    @Override // ht4.l0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean replace(a0 a0Var) {
        if (a0Var == null || x8.K0(a0Var.field_openId) || x8.K0(a0Var.field_brandUsername)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizKFStorage", "wrong argument", null);
            return false;
        }
        boolean z16 = this.f17823d.d("BizKF", a0.f17781x.f264826b, a0Var.convertTo()) > 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFStorage", "replace: openId=%s, brandUsername=%s, ret=%s ", a0Var.field_openId, a0Var.field_brandUsername, Boolean.valueOf(z16));
        return z16;
    }

    public int x0(String str) {
        if (x8.K0(str)) {
            return -1;
        }
        int iDelete = this.f17823d.delete("BizKF", "brandUsername = ?", new String[]{str});
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFStorage", "deleteKFWorker by brand username(u:%s, r:%d).", str, Integer.valueOf(iDelete));
        return iDelete;
    }
}
