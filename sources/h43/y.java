package h43;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class y implements Cloneable {

    /* renamed from: y, reason: collision with root package name */
    public byte[] f259065y;

    /* renamed from: z, reason: collision with root package name */
    public int f259066z = -1;

    /* renamed from: d, reason: collision with root package name */
    public String f259047d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f259048e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f259049f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f259050g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f259051h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f259052i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f259053m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f259054n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f259055o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f259056p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f259057q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f259058r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f259059s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f259060t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f259061u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f259062v = 0;

    /* renamed from: w, reason: collision with root package name */
    public String f259063w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f259064x = "";

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public y clone() {
        try {
            return (y) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public void b(Cursor cursor) {
        this.f259047d = cursor.getString(0);
        this.f259048e = cursor.getInt(1);
        this.f259049f = cursor.getLong(2);
        this.f259050g = cursor.getLong(3);
        this.f259051h = cursor.getString(4);
        this.f259052i = cursor.getString(5);
        this.f259053m = cursor.getString(6);
        this.f259054n = cursor.getInt(7);
        this.f259055o = cursor.getInt(8);
        this.f259056p = cursor.getInt(9);
        this.f259057q = cursor.getInt(10);
        this.f259058r = cursor.getInt(11);
        this.f259059s = cursor.getInt(12);
        this.f259060t = cursor.getInt(13);
        this.f259061u = cursor.getInt(14);
        this.f259062v = cursor.getInt(15);
        this.f259063w = cursor.getString(16);
        this.f259064x = cursor.getString(17);
    }

    public String c() {
        String str = this.f259047d;
        return str == null ? "" : str;
    }

    public String d() {
        String str = this.f259051h;
        return str == null ? "" : str;
    }

    public String e() {
        String str = this.f259053m;
        return str == null ? "" : str;
    }

    public String toString() {
        return "MasSendInfo{clientid='" + this.f259047d + "', createTime=" + this.f259049f + ", msgType=" + this.f259055o + ", massMsgId='" + this.f259063w + "', flag=" + this.f259066z + '}';
    }
}
