package eq3;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import gl.d4;
import gl.w9;
import wq4.fy5;
import wq4.xq5;

/* loaded from: classes9.dex */
public class r extends w9 {

    /* renamed from: y0 */
    public static final ht4.e0 f223174y0 = w9.initAutoDBInfo(r.class);

    /* renamed from: p0 */
    public int f223175p0 = -1;

    /* renamed from: x0 */
    public int f223176x0;

    public r() {
        this.field_insertBatch = 2;
    }

    public String D0() {
        if (!x8.K0(this.field_regionCode)) {
            String[] strArrSplit = this.field_regionCode.split("_");
            if (strArrSplit.length > 0) {
                if (strArrSplit.length <= 2 || !strArrSplit[0].equalsIgnoreCase("cn")) {
                    this.field_province = e9.k().i(strArrSplit[0]);
                } else {
                    this.field_province = e9.k().j(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return this.field_province;
    }

    @Override // gl.w9, ht4.f0
    public ContentValues convertTo() {
        int iIntValue;
        ContentValues contentValues = new ContentValues();
        if ((this.f223175p0 & 2) != 0) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if ((this.f223175p0 & 4) != 0) {
            contentValues.put("nickname", this.field_nickname);
        }
        if ((this.f223175p0 & 8) != 0) {
            contentValues.put("province", D0());
        }
        if ((this.f223175p0 & 16) != 0) {
            contentValues.put("city", y0());
        }
        if ((this.f223175p0 & 32) != 0) {
            contentValues.put("signature", this.field_signature);
        }
        if ((this.f223175p0 & 64) != 0) {
            contentValues.put("distance", this.field_distance);
        }
        if ((this.f223175p0 & 128) != 0) {
            contentValues.put("sex", Integer.valueOf(this.field_sex));
        }
        if ((this.f223175p0 & 256) != 0) {
            contentValues.put("imgstatus", Integer.valueOf(this.field_imgstatus));
        }
        if ((this.f223175p0 & 512) != 0) {
            contentValues.put("hasHDImg", Integer.valueOf(this.field_hasHDImg));
        }
        if ((this.f223175p0 & 1024) != 0) {
            contentValues.put("insertBatch", Integer.valueOf(this.field_insertBatch));
        }
        if ((this.f223175p0 & 2048) != 0) {
            contentValues.put("reserved1", Integer.valueOf(this.field_reserved1));
        }
        if ((this.f223175p0 & 4096) != 0) {
            contentValues.put("reserved2", Integer.valueOf(this.field_reserved2));
        }
        if ((this.f223175p0 & 8192) != 0) {
            contentValues.put("reserved3", this.field_reserved3);
        }
        if ((this.f223175p0 & 16384) != 0) {
            try {
                iIntValue = Integer.valueOf(this.field_reserved4).intValue();
            } catch (Throwable unused) {
                iIntValue = 0;
            }
            contentValues.put("reserved4", Integer.valueOf(iIntValue));
        }
        if ((this.f223175p0 & 32768) != 0) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if ((this.f223175p0 & 65536) != 0) {
            contentValues.put("lvbuffer", this.field_lvbuffer);
        }
        if ((this.f223175p0 & 131072) != 0) {
            contentValues.put("regionCode", this.field_regionCode);
        }
        if ((this.f223175p0 & 262144) != 0) {
            contentValues.put("snsFlag", Integer.valueOf(this.field_snsFlag));
        }
        if ((this.f223175p0 & 524288) != 0) {
            contentValues.put("sns_bgurl", this.field_sns_bgurl);
        }
        return contentValues;
    }

    @Override // gl.w9, ht4.f0
    public ht4.e0 getDBInfo() {
        return f223174y0;
    }

    public String y0() {
        if (!x8.K0(this.field_regionCode)) {
            String[] strArrSplit = this.field_regionCode.split("_");
            if (strArrSplit.length > 0) {
                if (strArrSplit.length > 2) {
                    this.field_city = e9.k().h(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
                } else if (strArrSplit.length == 2) {
                    this.field_city = e9.k().j(strArrSplit[0], strArrSplit[1]);
                } else {
                    this.field_city = "";
                }
            }
        }
        return this.field_city;
    }

    public r(xq5 xq5Var) {
        this.field_username = xq5Var.f414557d;
        this.field_nickname = xq5Var.f414558e;
        this.field_signature = xq5Var.f414561h;
        this.field_distance = xq5Var.f414562i;
        this.field_reserved4 = String.valueOf(xq5Var.f414567q);
        this.field_sex = xq5Var.f414563m;
        this.field_imgstatus = xq5Var.f414564n;
        this.field_hasHDImg = xq5Var.f414565o;
        this.field_reserved1 = xq5Var.f414571u;
        this.field_reserved3 = xq5Var.f414572v;
        this.field_insertBatch = 2;
        fy5 fy5Var = xq5Var.f414575y;
        if (fy5Var != null) {
            this.field_snsFlag = fy5Var.f399500d;
            this.field_sns_bgurl = fy5Var.f399501e;
        }
        String str = xq5Var.f414559f;
        this.field_province = str;
        String str2 = xq5Var.f414560g;
        this.field_city = str2;
        this.field_regionCode = e9.q(xq5Var.f414576z, str, str2);
    }
}
