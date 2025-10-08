package dg0;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.r4;
import gl.ia;
import ht4.i0;
import ht4.l0;

/* loaded from: classes9.dex */
public class d extends l0 {

    /* renamed from: e */
    public static final String[] f211081e = {l0.getCreateSQLs(ia.B, "SnsFeature")};

    /* renamed from: d */
    public final i0 f211082d;

    public d(i0 i0Var) {
        super(i0Var, ia.B, "SnsFeature", f211081e);
        this.f211082d = i0Var;
        if (r4.G().getLong("SnsFeatureStorage_create_time_v1", 0L) == 0) {
            r4.G().putLong("SnsFeatureStorage_create_time_v1", System.currentTimeMillis());
        }
    }

    public int G0(String str, int i16, int i17, long j16, long j17, int i18, int i19) {
        return O0(str, i16, i17, j16, j17, i18, i19, false, "");
    }

    public int O0(String str, int i16, int i17, long j16, long j17, int i18, int i19, boolean z16, String str2) {
        StringBuilder sb6 = new StringBuilder("SELECT COUNT(*) FROM (select * from SnsFeature where timestamp >= ? and timestamp <= ? and type = ? and action = ?");
        if (i18 >= 0) {
            sb6.append(" and dayOfWeek = ");
            sb6.append(i18);
        }
        if (i19 >= 0) {
            sb6.append(" and dayOfWeek = ");
            sb6.append(i19);
        }
        if (z16) {
            sb6.append(" and weishang = 1");
        }
        if (!TextUtils.isEmpty(str2)) {
            sb6.append(" and city = '");
            sb6.append(str2);
            sb6.append("'");
        }
        if (!TextUtils.isEmpty(str)) {
            sb6.append(" and snsid = '");
            sb6.append(str);
            sb6.append("'");
        }
        sb6.append(")");
        Cursor cursorJ = this.f211082d.j(sb6.toString(), new String[]{String.valueOf(j16), String.valueOf(j17), String.valueOf(i17), String.valueOf(i16)});
        try {
            int i26 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
            cursorJ.close();
            return i26;
        } catch (Throwable th6) {
            if (cursorJ != null) {
                cursorJ.close();
            }
            throw th6;
        }
    }

    public void R0(ia iaVar) {
        boolean z16;
        String str = "select * from SnsFeature where owner = '" + iaVar.field_owner + "' and snsid = '" + iaVar.field_snsid + "' and type = ? and action = ?";
        String[] strArr = {String.valueOf(iaVar.field_type), String.valueOf(iaVar.field_action)};
        i0 i0Var = this.f211082d;
        Cursor cursorJ = i0Var.j(str, strArr);
        try {
            if (cursorJ.moveToFirst()) {
                cursorJ.close();
                z16 = true;
            } else {
                cursorJ.close();
                z16 = false;
            }
            if (z16) {
                return;
            }
            i0Var.c("SnsFeature", null, iaVar.convertTo());
        } catch (Throwable th6) {
            if (cursorJ != null) {
                cursorJ.close();
            }
            throw th6;
        }
    }

    public int x0(int i16, int i17, long j16, long j17, int i18, int i19) {
        return O0(null, i16, i17, j16, j17, i18, i19, false, "");
    }
}
