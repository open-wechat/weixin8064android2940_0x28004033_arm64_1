package kz0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f294646e = {l0.getCreateSQLs(c.f294645t, "AARecord")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f294647f = {"*", "rowid"};

    /* renamed from: g, reason: collision with root package name */
    public static final Map f294648g = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final i0 f294649d;

    public d(i0 i0Var) {
        super(i0Var, c.f294645t, "AARecord", null);
        this.f294649d = i0Var;
    }

    public c G0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorK = this.f294649d.k("AARecord", f294647f, "billNo=?", new String[]{str}, null, null, null, 2);
        try {
            try {
                if (cursorK.moveToFirst()) {
                    c cVar = new c();
                    cVar.convertFrom(cursorK);
                    cursorK.close();
                    return cVar;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.AARecordStorage", "getRecordByBillno error: %s", e16.getMessage());
                if (cursorK != null) {
                }
            }
            cursorK.close();
            return null;
        } catch (Throwable th6) {
            if (cursorK != null) {
                cursorK.close();
            }
            throw th6;
        }
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean insert(c cVar) {
        if (cVar != null) {
            Map map = f294648g;
            if (((HashMap) map).containsKey(cVar.field_billNo)) {
                ((HashMap) map).put(cVar.field_billNo, cVar);
            }
        }
        return super.insert(cVar);
    }

    @Override // ht4.l0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean replace(c cVar) {
        if (cVar != null) {
            Map map = f294648g;
            if (((HashMap) map).containsKey(cVar.field_billNo)) {
                ((HashMap) map).put(cVar.field_billNo, cVar);
            }
        }
        return super.replace(cVar);
    }

    @Override // ht4.l0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean delete(c cVar, String... strArr) {
        if (cVar != null) {
            Map map = f294648g;
            if (((HashMap) map).containsKey(cVar.field_billNo)) {
                ((HashMap) map).remove(cVar.field_billNo);
            }
        }
        return super.delete(cVar, strArr);
    }
}
