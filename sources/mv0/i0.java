package mv0;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;

/* loaded from: classes8.dex */
public class i0 {

    /* renamed from: l, reason: collision with root package name */
    public int f307254l = -1;

    /* renamed from: a, reason: collision with root package name */
    public int f307243a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f307244b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f307245c = "";

    /* renamed from: d, reason: collision with root package name */
    public int f307246d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f307247e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f307248f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f307249g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f307250h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f307251i = "";

    /* renamed from: j, reason: collision with root package name */
    public int f307252j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f307253k = 0;

    public void a(Cursor cursor) {
        this.f307244b = cursor.getInt(2);
        this.f307245c = cursor.getString(3);
        this.f307246d = cursor.getInt(4);
        this.f307247e = cursor.getString(5);
        this.f307248f = cursor.getInt(6);
        this.f307250h = cursor.getString(8);
        this.f307251i = cursor.getString(9);
        this.f307249g = cursor.getInt(7);
        this.f307253k = cursor.getInt(11);
        this.f307243a = cursor.getInt(1);
        this.f307252j = cursor.getInt(10);
        cursor.getString(0);
    }

    public ContentValues b() {
        ContentValues contentValues = new ContentValues();
        if ((this.f307254l & 2) != 0) {
            contentValues.put(d4.COL_ID, Integer.valueOf(this.f307243a));
        }
        if ((this.f307254l & 4) != 0) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.f307244b));
        }
        if ((this.f307254l & 8) != 0) {
            String str = this.f307245c;
            if (str == null) {
                str = "";
            }
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
        }
        if ((this.f307254l & 16) != 0) {
            contentValues.put("size", Integer.valueOf(this.f307246d));
        }
        if ((this.f307254l & 32) != 0) {
            String str2 = this.f307247e;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("packname", str2);
        }
        if ((this.f307254l & 64) != 0) {
            contentValues.put("status", Integer.valueOf(this.f307248f));
        }
        if ((this.f307254l & 128) != 0) {
            contentValues.put("type", Integer.valueOf(this.f307249g));
        }
        if ((this.f307254l & 256) != 0) {
            String str3 = this.f307250h;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("reserved1", str3);
        }
        if ((this.f307254l & 512) != 0) {
            String str4 = this.f307251i;
            contentValues.put("reserved2", str4 != null ? str4 : "");
        }
        if ((this.f307254l & 1024) != 0) {
            contentValues.put("reserved3", Integer.valueOf(this.f307252j));
        }
        if ((this.f307254l & 2048) != 0) {
            contentValues.put("reserved4", Integer.valueOf(this.f307253k));
        }
        if ((this.f307254l & 1) != 0) {
            contentValues.put(d4.COL_LOCALID, this.f307243a + "_" + this.f307249g);
        }
        return contentValues;
    }
}
