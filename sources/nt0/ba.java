package nt0;

import android.database.Cursor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ba {

    /* renamed from: s */
    public boolean f314140s = false;

    /* renamed from: t */
    public int f314141t = 0;

    /* renamed from: u */
    public int f314142u = 0;

    /* renamed from: v */
    public int f314143v = 0;

    /* renamed from: w */
    public String f314144w = "";

    /* renamed from: x */
    public int f314145x = -1;

    /* renamed from: a */
    public String f314122a = "";

    /* renamed from: b */
    public long f314123b = 0;

    /* renamed from: c */
    public int f314124c = 0;

    /* renamed from: d */
    public String f314125d = "";

    /* renamed from: e */
    public String f314126e = "";

    /* renamed from: f */
    public String f314127f = "";

    /* renamed from: g */
    public String f314128g = "";

    /* renamed from: h */
    public String f314129h = "";

    /* renamed from: i */
    public long f314130i = 0;

    /* renamed from: j */
    public String f314131j = "";

    /* renamed from: k */
    public String f314132k = "";

    /* renamed from: l */
    public int f314133l = 0;

    /* renamed from: m */
    public String f314134m = "";

    /* renamed from: n */
    public String f314135n = "";

    /* renamed from: o */
    public int f314136o = 0;

    /* renamed from: p */
    public long f314137p = 0;

    /* renamed from: q */
    public String f314138q = "";

    /* renamed from: r */
    public String f314139r = "";

    public static String e(int i16) {
        if (i16 == 20) {
            return "newsapp";
        }
        if (i16 == 11) {
            return "blogapp";
        }
        nh5.a.g("INFO TYPE NEITHER NEWS NOR WEIBO", false);
        return null;
    }

    public void a(Cursor cursor) {
        this.f314122a = cursor.getString(0);
        this.f314123b = cursor.getLong(1);
        this.f314124c = cursor.getInt(2);
        this.f314125d = cursor.getString(3);
        this.f314126e = cursor.getString(4);
        this.f314127f = cursor.getString(5);
        this.f314128g = cursor.getString(6);
        this.f314129h = cursor.getString(7);
        this.f314130i = cursor.getLong(8);
        this.f314131j = cursor.getString(9);
        this.f314132k = cursor.getString(10);
        this.f314133l = cursor.getInt(11);
        this.f314134m = cursor.getString(12);
        this.f314135n = cursor.getString(13);
        this.f314136o = cursor.getInt(14);
        this.f314137p = cursor.getLong(15);
        this.f314138q = cursor.getString(16);
        this.f314139r = cursor.getString(17);
    }

    public void b(int i16, int i17, String str, int i18) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("videoLength", Integer.valueOf(i16));
            jSONObject.putOpt("subType", Integer.valueOf(i17));
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject.putOpt("groupId", str);
            jSONObject.putOpt("tweetType", Integer.valueOf(i18));
            this.f314139r = jSONObject.toString();
        } catch (Exception unused) {
        }
    }

    public String c() {
        String[] strArrSplit;
        String str = this.f314134m;
        return (str == null || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) ? "" : strArrSplit[0];
    }

    public String d() {
        String str = this.f314135n;
        return str == null ? "" : str;
    }

    public String f() {
        String str = this.f314126e;
        return str == null ? "" : str;
    }

    public String g() {
        String str = this.f314122a;
        return str == null ? "" : str;
    }

    public String h() {
        String str = this.f314127f;
        return str == null ? "" : str;
    }

    public final void i() {
        if (this.f314140s || com.tencent.mm.sdk.platformtools.x8.K0(this.f314139r)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.f314139r);
            this.f314141t = jSONObject.optInt("videoLength", 0);
            int iOptInt = jSONObject.optInt("subType", 0);
            if (iOptInt == 1) {
                this.f314142u = iOptInt;
            } else {
                this.f314142u = 0;
            }
            this.f314144w = jSONObject.optString("groupId", "");
            this.f314143v = jSONObject.optInt("tweetType", 0);
        } catch (Exception unused) {
        }
        this.f314140s = true;
    }
}
