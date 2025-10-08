package wf0;

import android.content.ContentValues;
import android.database.Cursor;
import gl.o6;
import ht4.i0;
import ht4.l0;

/* loaded from: classes9.dex */
public class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f391538e;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f391539d;

    static {
        lt4.i0 i0Var = o6.D;
        f391538e = new String[]{l0.getCreateSQLs(o6.f251491p1, "KeyNodeInfo"), "ALTER TABLE KeyNodeInfo ADD COLUMN predict_type int"};
    }

    public d(i0 i0Var) {
        super(i0Var, o6.f251491p1, "KeyNodeInfo", f391538e);
        this.f391539d = i0Var;
    }

    public boolean G0(o6 o6Var) {
        if (o6Var == null) {
            return false;
        }
        ContentValues contentValuesConvertTo = o6Var.convertTo();
        StringBuilder sb6 = new StringBuilder("type=? and id='");
        sb6.append(o6Var.field_id);
        sb6.append("'");
        return this.f391539d.e("KeyNodeInfo", contentValuesConvertTo, sb6.toString(), new String[]{String.valueOf(o6Var.field_type)}) > 0;
    }

    public o6 x0(String str, String str2) {
        Cursor cursorJ = this.f391539d.j("select * from KeyNodeInfo where type = '" + str + "' and id = '" + str2 + "'", null);
        try {
            if (!cursorJ.moveToFirst()) {
                cursorJ.close();
                return null;
            }
            o6 o6Var = new o6();
            o6Var.convertFrom(cursorJ);
            cursorJ.close();
            return o6Var;
        } catch (Throwable th6) {
            if (cursorJ != null) {
                cursorJ.close();
            }
            throw th6;
        }
    }
}
