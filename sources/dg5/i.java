package dg5;

import gg5.t0;
import gg5.u3;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public boolean f211233a = false;

    /* renamed from: b, reason: collision with root package name */
    public int f211234b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f211235c = -1;

    /* renamed from: d, reason: collision with root package name */
    public String f211236d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f211237e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f211238f = 1;

    /* renamed from: g, reason: collision with root package name */
    public String f211239g = null;

    /* renamed from: h, reason: collision with root package name */
    public long f211240h = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f211241i = -1;

    /* renamed from: j, reason: collision with root package name */
    public long f211242j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f211243k = 0;

    public void a(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f211241i = jCurrentTimeMillis;
        this.f211242j = jCurrentTimeMillis - this.f211240h;
        this.f211243k = i16;
        StringBuilder sb6 = new StringBuilder("20250904,");
        sb6.append(this.f211233a ? "1" : "0");
        sb6.append(",");
        sb6.append(this.f211234b);
        sb6.append(",");
        sb6.append(this.f211235c);
        sb6.append(",");
        sb6.append(this.f211240h);
        sb6.append(",");
        sb6.append(this.f211241i);
        sb6.append(",");
        sb6.append(this.f211242j);
        sb6.append(",");
        sb6.append(this.f211243k);
        sb6.append(",");
        sb6.append(this.f211236d);
        sb6.append(",");
        sb6.append(this.f211237e);
        sb6.append(",");
        sb6.append(XWalkEnvironment.dumpAppInfo());
        sb6.append(",");
        sb6.append(XWalkEnvironment.f321769c.getPackageName());
        sb6.append(",");
        sb6.append(u3.b());
        sb6.append(",");
        sb6.append(this.f211238f != 1 ? "2" : "1");
        sb6.append(",");
        com.tencent.xweb.b.m().getClass();
        sb6.append(com.tencent.xweb.b.f204200b);
        sb6.append(",");
        sb6.append(this.f211239g);
        String string = sb6.toString();
        w3.f("KVReportForInstallRuntime", "report:" + string);
        t0.t(24763, string);
    }

    public void b(eg5.f fVar) {
        String strB;
        this.f211233a = fVar.f221240d;
        this.f211234b = fVar.f221241e;
        this.f211235c = fVar.f221244h;
        this.f211236d = fVar.f221243g;
        this.f211238f = fVar.f221248l;
        try {
            strB = fVar.b();
        } catch (Exception unused) {
            strB = "";
        }
        this.f211239g = strB;
    }
}
