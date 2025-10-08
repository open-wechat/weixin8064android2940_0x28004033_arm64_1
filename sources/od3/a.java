package od3;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import nd3.q;

/* loaded from: classes10.dex */
public class a extends l0 {

    /* renamed from: e */
    public static final String[] f318767e = {l0.getCreateSQLs(q.f310343t, "OfflineOrderStatus")};

    /* renamed from: d */
    public final i0 f318768d;

    public a(i0 i0Var) {
        super(i0Var, q.f310343t, "OfflineOrderStatus", null);
        this.f318768d = i0Var;
    }

    public String G0(int i16) {
        Cursor cursorA = this.f318768d.a(String.format("SELECT * FROM %s ORDER BY %s DESC LIMIT %d;", "OfflineOrderStatus", "rowid", Integer.valueOf(i16)), null, 2);
        String str = "";
        if (cursorA == null) {
            m2.e("MicroMsg.OfflineOrderStatusStorage", "getAllOrdersInfo: error.cursor is null\n", null);
        } else {
            int i17 = 0;
            while (cursorA.moveToNext() && (i17 = i17 + 1) <= i16) {
                for (int i18 = 0; i18 < cursorA.getColumnCount(); i18++) {
                    str = str + cursorA.getColumnName(i18) + ": " + cursorA.getString(i18) + ", ";
                }
                str = str + ";";
            }
            cursorA.close();
        }
        return str;
    }

    public q O0(String str) {
        Cursor cursorA = this.f318768d.a("select * from OfflineOrderStatus where reqkey=?", new String[]{str}, 2);
        q qVar = null;
        if (cursorA == null) {
            return null;
        }
        cursorA.moveToFirst();
        m2.j("MicroMsg.OfflineOrderStatusStorage", "in getOrderStatusByTranId: cursor.isAfterLast() = " + cursorA.isAfterLast(), null);
        if (!cursorA.isAfterLast()) {
            qVar = new q();
            qVar.convertFrom(cursorA);
        }
        cursorA.close();
        return qVar;
    }

    public int R0() {
        Cursor cursorA = this.f318768d.a(String.format("SELECT COUNT(*) FROM %s;", "OfflineOrderStatus"), null, 2);
        int i16 = 0;
        if (cursorA == null) {
            m2.e("MicroMsg.OfflineOrderStatusStorage", "getOrdersCount: error.cursor is null\n", null);
        } else {
            if (cursorA.moveToNext() && cursorA.getColumnCount() > 0) {
                i16 = cursorA.getInt(0);
            }
            cursorA.close();
        }
        return i16;
    }

    public void S0(String str) {
        q qVarO0 = O0(str);
        if (qVarO0 != null) {
            qVarO0.field_status = -1;
        } else {
            qVarO0 = new q();
            qVarO0.field_reqkey = str;
            qVarO0.field_status = -1;
        }
        d1(qVarO0);
    }

    public void d1(q qVar) {
        boolean z16;
        String str = qVar.field_reqkey;
        if (str == null) {
            m2.e("MicroMsg.OfflineOrderStatusStorage", "status.field_reqkey is null", null);
            return;
        }
        Cursor cursorA = this.f318768d.a("select * from OfflineOrderStatus where reqkey=?", new String[]{str}, 2);
        if (cursorA == null) {
            z16 = false;
        } else {
            cursorA.moveToFirst();
            z16 = !cursorA.isAfterLast();
            cursorA.close();
        }
        if (z16) {
            m2.j("MicroMsg.OfflineOrderStatusStorage", "saveOfflineOrderStatus: update reqKey: %s,  status: %d ", qVar.field_reqkey, Integer.valueOf(qVar.field_status));
            update(qVar, new String[0]);
        } else {
            m2.j("MicroMsg.OfflineOrderStatusStorage", "saveOfflineOrderStatus: insert reqKey: %s,  status: %d ", qVar.field_reqkey, Integer.valueOf(qVar.field_status));
            insert(qVar);
        }
    }

    public q x0() {
        q qVar;
        m2.j("MicroMsg.OfflineOrderStatusStorage", "in getLastestOrder: orders count: %d, latest 3 orders: %s", Integer.valueOf(R0()), G0(3));
        Cursor cursorA = this.f318768d.a("SELECT * FROM OfflineOrderStatus WHERE status!=-1 ORDER BY rowid DESC LIMIT 1", null, 2);
        if (cursorA == null) {
            return null;
        }
        cursorA.moveToFirst();
        if (!cursorA.isAfterLast()) {
            qVar = new q();
            qVar.convertFrom(cursorA);
        } else {
            qVar = null;
        }
        cursorA.close();
        if (qVar != null) {
            m2.j("MicroMsg.OfflineOrderStatusStorage", "getLastestOrder status = " + qVar.field_status, null);
        } else {
            m2.j("MicroMsg.OfflineOrderStatusStorage", "getLastestOrder null", null);
        }
        return qVar;
    }
}
