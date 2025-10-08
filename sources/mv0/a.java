package mv0;

import android.content.ContentValues;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import gl.d4;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: h, reason: collision with root package name */
    public int f307169h = -1;

    /* renamed from: a, reason: collision with root package name */
    public String f307162a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f307163b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f307164c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f307165d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f307166e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f307167f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f307168g = 0;

    public ContentValues a() {
        ContentValues contentValues = new ContentValues();
        if ((this.f307169h & 1) != 0) {
            String str = this.f307162a;
            if (str == null) {
                str = "";
            }
            contentValues.put(d4.COL_USERNAME, str);
        }
        if ((this.f307169h & 2) != 0) {
            contentValues.put("bgflag", Integer.valueOf(this.f307163b));
        }
        if ((this.f307169h & 4) != 0) {
            String str2 = this.f307164c;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        }
        if ((this.f307169h & 8) != 0) {
            String str3 = this.f307165d;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("reserved1", str3);
        }
        if ((this.f307169h & 16) != 0) {
            String str4 = this.f307166e;
            contentValues.put("reserved2", str4 != null ? str4 : "");
        }
        if ((this.f307169h & 32) != 0) {
            contentValues.put("reserved3", Integer.valueOf(this.f307167f));
        }
        if ((this.f307169h & 64) != 0) {
            contentValues.put("reserved4", Integer.valueOf(this.f307168g));
        }
        return contentValues;
    }
}
