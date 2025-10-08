package dg0;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.r4;
import gl.h7;
import ht4.i0;
import ht4.l0;

/* loaded from: classes9.dex */
public class c extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f211079e = {l0.getCreateSQLs(h7.D, "LiveHomeRedDotEvent")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f211080d;

    public c(i0 i0Var) {
        super(i0Var, h7.D, "LiveHomeRedDotEvent", f211079e);
        this.f211080d = i0Var;
        if (r4.G().getLong("LiveHomePageRedDot_create_time_v1", 0L) == 0) {
            r4.G().putLong("LiveHomePageRedDot_create_time_v1", System.currentTimeMillis());
        }
    }

    public boolean G0(h7 h7Var) {
        Cursor cursorJ = this.f211080d.j("select * from LiveHomeRedDotEvent where reddotId = '" + h7Var.field_reddotId + "' and action = ?", new String[]{String.valueOf(h7Var.field_action)});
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

    public void O0(h7 h7Var) {
        if (TextUtils.isEmpty(h7Var.field_reddotId)) {
            return;
        }
        if (h7Var.field_action == 2) {
            h7Var.field_action = 1;
            if (!G0(h7Var)) {
                return;
            } else {
                h7Var.field_action = 2;
            }
        }
        if (G0(h7Var)) {
            return;
        }
        this.f211080d.c("LiveHomeRedDotEvent", null, h7Var.convertTo());
    }

    public int x0(String str, String str2, int i16, boolean z16, long j16, long j17, int i17, int i18) {
        StringBuilder sb6 = new StringBuilder("SELECT COUNT(*) FROM (select * from LiveHomeRedDotEvent where timestamp >= ? and timestamp <= ? and action = ?");
        if (i17 >= 0) {
            sb6.append(" and dayOfWeek = ");
            sb6.append(i17);
        }
        if (i18 >= 0) {
            sb6.append(" and dayOfWeek = ");
            sb6.append(i18);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb6.append(" and anchorId = '");
            sb6.append(str2);
            sb6.append("'");
        }
        if (!TextUtils.isEmpty(str)) {
            sb6.append(" and reddotId = '");
            sb6.append(str);
            sb6.append("'");
        }
        if (z16) {
            sb6.append(" and hasDisturbance = 1");
        }
        sb6.append(")");
        Cursor cursorJ = this.f211080d.j(sb6.toString(), new String[]{String.valueOf(j16), String.valueOf(j17), String.valueOf(i16)});
        try {
            int i19 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
            cursorJ.close();
            return i19;
        } catch (Throwable th6) {
            if (cursorJ != null) {
                cursorJ.close();
            }
            throw th6;
        }
    }
}
