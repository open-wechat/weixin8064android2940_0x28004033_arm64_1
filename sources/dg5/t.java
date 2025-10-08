package dg5;

import android.os.Looper;
import gg5.t0;
import gg5.u3;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class t {

    /* renamed from: y, reason: collision with root package name */
    public static boolean f211278y;

    /* renamed from: a, reason: collision with root package name */
    public boolean f211279a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f211280b = true;

    /* renamed from: c, reason: collision with root package name */
    public boolean f211281c = false;

    /* renamed from: d, reason: collision with root package name */
    public String f211282d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f211283e = "others";

    /* renamed from: f, reason: collision with root package name */
    public long f211284f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f211285g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f211286h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f211287i = 1;

    /* renamed from: j, reason: collision with root package name */
    public long f211288j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f211289k = -1;

    /* renamed from: l, reason: collision with root package name */
    public long f211290l = -1;

    /* renamed from: m, reason: collision with root package name */
    public long f211291m = -1;

    /* renamed from: n, reason: collision with root package name */
    public long f211292n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f211293o = 1;

    /* renamed from: p, reason: collision with root package name */
    public int f211294p = -1;

    /* renamed from: q, reason: collision with root package name */
    public long f211295q = -1;

    /* renamed from: r, reason: collision with root package name */
    public long f211296r = -1;

    /* renamed from: s, reason: collision with root package name */
    public long f211297s = -1;

    /* renamed from: t, reason: collision with root package name */
    public int f211298t = 1;

    /* renamed from: u, reason: collision with root package name */
    public int f211299u = -1;

    /* renamed from: v, reason: collision with root package name */
    public long f211300v = -1;

    /* renamed from: w, reason: collision with root package name */
    public long f211301w = -1;

    /* renamed from: x, reason: collision with root package name */
    public long f211302x = -1;

    public void a(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f211285g = jCurrentTimeMillis;
        this.f211286h = jCurrentTimeMillis - this.f211284f;
        this.f211287i = i16;
        if (i16 == 1 && !f211278y) {
            f211278y = true;
            this.f211281c = true;
        }
        w3.f("KVReportForWebView", "finishCreateWebView, isFirstCreatedWebView:" + this.f211281c);
        StringBuilder sb6 = new StringBuilder("20250904,");
        sb6.append(XWalkEnvironment.d());
        sb6.append(",");
        sb6.append(this.f211279a ? "1" : "0");
        sb6.append(",");
        sb6.append(this.f211280b ? "1" : "0");
        sb6.append(",");
        sb6.append(this.f211282d);
        sb6.append(",");
        sb6.append(this.f211284f);
        sb6.append(",");
        sb6.append(this.f211285g);
        sb6.append(",");
        sb6.append(this.f211286h);
        sb6.append(",");
        sb6.append(this.f211287i);
        sb6.append(",");
        sb6.append(this.f211288j);
        sb6.append(",");
        sb6.append(this.f211289k);
        sb6.append(",");
        sb6.append(this.f211290l);
        sb6.append(",");
        sb6.append(this.f211291m);
        sb6.append(",");
        sb6.append(this.f211292n);
        sb6.append(",");
        sb6.append(this.f211293o);
        sb6.append(",");
        sb6.append(this.f211294p);
        sb6.append(",");
        sb6.append(this.f211295q);
        sb6.append(",");
        sb6.append(this.f211296r);
        sb6.append(",");
        sb6.append(this.f211297s);
        sb6.append(",");
        sb6.append(this.f211298t);
        sb6.append(",");
        sb6.append(this.f211299u);
        sb6.append(",");
        sb6.append(this.f211300v);
        sb6.append(",");
        sb6.append(this.f211301w);
        sb6.append(",");
        sb6.append(this.f211302x);
        sb6.append(",");
        sb6.append(this.f211281c ? "1" : "0");
        sb6.append(",");
        sb6.append(XWalkEnvironment.f321769c.getPackageName());
        sb6.append(",");
        sb6.append(Looper.myLooper() != Looper.getMainLooper() ? 0 : 1);
        sb6.append(",");
        sb6.append(u3.b());
        sb6.append(",");
        sb6.append(this.f211283e);
        sb6.append(",");
        com.tencent.xweb.b.m().getClass();
        sb6.append(com.tencent.xweb.b.f204200b);
        String string = sb6.toString();
        w3.f("KVReportForWebView", "report:" + string);
        t0.t(24340, string);
    }
}
