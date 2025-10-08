package nc3;

import android.database.Cursor;
import com.tencent.mm.plugin.newtips.model.d;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;

/* loaded from: classes9.dex */
public class a extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f309905e = {l0.getCreateSQLs(d.L, "NewTipsInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f309906d;

    public a(i0 i0Var) {
        super(i0Var, d.L, "NewTipsInfo", null);
        this.f309906d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(d dVar) {
        if (dVar == null) {
            m2.e("MicroMsg.NewTipsCompatInfoStorage", "NewTipsCompatInfo is null!", null);
            return false;
        }
        int i16 = dVar.field_tipId;
        if (i16 <= 0) {
            m2.e("MicroMsg.NewTipsCompatInfoStorage", "newTipsId is error, tipsId = %s", Integer.valueOf(i16));
            return false;
        }
        boolean zInsertNotify = insertNotify(dVar, false);
        if (zInsertNotify) {
            doNotify(dVar.field_tipId + "", 2, Integer.valueOf(dVar.field_tipId));
        }
        return zInsertNotify;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean update(d dVar, String... strArr) {
        if (dVar == null) {
            m2.e("MicroMsg.NewTipsCompatInfoStorage", "NewTipsCompatInfo is null!", null);
            return false;
        }
        boolean zUpdateNotify = super.updateNotify(dVar, false, strArr);
        if (zUpdateNotify) {
            doNotify(dVar.field_tipId + "", 3, Integer.valueOf(dVar.field_tipId));
        }
        return zUpdateNotify;
    }

    public d x0(int i16) {
        i0 i0Var = this.f309906d;
        if (i0Var == null) {
            m2.e("MicroMsg.NewTipsCompatInfoStorage", "getByTipsId, but db is null, return", null);
            return null;
        }
        Cursor cursorK = i0Var.k("NewTipsInfo", null, "tipId=?", new String[]{"" + i16}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            m2.s("MicroMsg.NewTipsCompatInfoStorage", "getByTipsId:%d, no data", Integer.valueOf(i16));
            cursorK.close();
            return null;
        }
        d dVar = new d();
        try {
            dVar.convertFrom(cursorK);
            cursorK.close();
            return dVar;
        } catch (Exception unused) {
            m2.e("MicroMsg.NewTipsCompatInfoStorage", "getByTipsId convertFrom(cu) cause IlleagalStateException, return null", null);
            cursorK.close();
            return null;
        }
    }
}
