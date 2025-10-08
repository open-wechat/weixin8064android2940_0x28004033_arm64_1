package dg0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.r4;
import gl.g7;
import ht4.i0;
import ht4.l0;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f211077e = {l0.getCreateSQLs(g7.f249675t, "LiveHomeNoRedDotEvent")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f211078d;

    public b(i0 i0Var) {
        super(i0Var, g7.f249675t, "LiveHomeNoRedDotEvent", f211077e);
        this.f211078d = i0Var;
        if (r4.G().getLong("LiveHomePageRedDot_create_time_v1", 0L) == 0) {
            r4.G().putLong("LiveHomePageRedDot_create_time_v1", System.currentTimeMillis());
        }
    }

    public void G0(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jCurrentTimeMillis));
        int i17 = calendar.get(11);
        int i18 = calendar.get(7);
        g7 g7Var = new g7();
        g7Var.field_timestamp = jCurrentTimeMillis;
        g7Var.field_dayOfWeek = i18;
        g7Var.field_hourOfDay = i17;
        g7Var.field_hasDisturbance = sr.c.f357999a ? 1 : 0;
        g7Var.field_action = i16;
        this.f211078d.c("LiveHomeNoRedDotEvent", null, g7Var.convertTo());
    }

    public int x0(int i16, boolean z16, long j16, long j17, int i17, int i18) {
        StringBuilder sb6 = new StringBuilder("SELECT COUNT(*) FROM (select * from LiveHomeNoRedDotEvent where timestamp >= ? and timestamp <= ? and action = ?");
        if (i17 >= 0) {
            sb6.append(" and dayOfWeek = ");
            sb6.append(i17);
        }
        if (i18 >= 0) {
            sb6.append(" and dayOfWeek = ");
            sb6.append(i18);
        }
        if (z16) {
            sb6.append(" and hasDisturbance = 1");
        }
        sb6.append(")");
        Cursor cursorJ = this.f211078d.j(sb6.toString(), new String[]{String.valueOf(j16), String.valueOf(j17), String.valueOf(i16)});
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
