package dg0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.r4;
import gl.y1;
import ht4.i0;
import ht4.l0;

/* loaded from: classes9.dex */
public class a extends l0 {

    /* renamed from: e */
    public static final String[] f211075e = {l0.getCreateSQLs(y1.f253710z, "ChattingEvent")};

    /* renamed from: d */
    public final i0 f211076d;

    public a(i0 i0Var) {
        super(i0Var, y1.f253710z, "ChattingEvent", f211075e);
        this.f211076d = i0Var;
        if (r4.G().getLong("ChattingEventStorage_create_time_v1", 0L) == 0) {
            r4.G().putLong("ChattingEventStorage_create_time_v1", System.currentTimeMillis());
        }
    }

    public void G0(y1 y1Var) {
        if (y1Var.field_msgid == 0) {
            return;
        }
        int i16 = y1Var.field_isfrom;
        i0 i0Var = this.f211076d;
        if (i16 == 0 && y1Var.field_action == 2) {
            y1Var.field_action = 1;
            if (!x0(y1Var)) {
                i0Var.c("ChattingEvent", null, y1Var.convertTo());
            }
            y1Var.field_action = 2;
        }
        if (x0(y1Var)) {
            return;
        }
        i0Var.c("ChattingEvent", null, y1Var.convertTo());
    }

    public final boolean x0(y1 y1Var) {
        Cursor cursorJ = this.f211076d.j("select * from ChattingEvent where talker = '" + y1Var.field_talker + "' and msgid = ? and type = ? and action = ?", new String[]{String.valueOf(y1Var.field_msgid), String.valueOf(y1Var.field_type), String.valueOf(y1Var.field_action)});
        try {
            if (cursorJ.moveToFirst()) {
                cursorJ.close();
                return true;
            }
            cursorJ.close();
            return false;
        } catch (Throwable th6) {
            if (cursorJ != null) {
                cursorJ.close();
            }
            throw th6;
        }
    }
}
