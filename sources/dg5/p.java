package dg5;

import com.tencent.xweb.WebView;
import gg5.t0;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class p {

    /* renamed from: b, reason: collision with root package name */
    public int f211264b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f211265c;

    /* renamed from: a, reason: collision with root package name */
    public int f211263a = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f211266d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f211267e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f211268f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f211269g = 1;

    /* renamed from: h, reason: collision with root package name */
    public long f211270h = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f211271i = -1;

    /* renamed from: j, reason: collision with root package name */
    public long f211272j = -1;

    /* renamed from: k, reason: collision with root package name */
    public long f211273k = -1;

    /* renamed from: l, reason: collision with root package name */
    public long f211274l = -1;

    /* renamed from: m, reason: collision with root package name */
    public long f211275m = -1;

    /* renamed from: n, reason: collision with root package name */
    public long f211276n = -1;

    /* renamed from: o, reason: collision with root package name */
    public long f211277o = -1;

    public void a(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f211267e = jCurrentTimeMillis;
        this.f211268f = jCurrentTimeMillis - this.f211266d;
        this.f211269g = i16;
        StringBuilder sb6 = new StringBuilder("20250904,");
        sb6.append(this.f211264b);
        sb6.append(",");
        sb6.append(WebView.getModuleName());
        sb6.append(",");
        sb6.append(this.f211263a);
        sb6.append(",");
        sb6.append(this.f211265c ? 1 : 2);
        sb6.append(",");
        sb6.append(this.f211266d);
        sb6.append(",");
        sb6.append(this.f211267e);
        sb6.append(",");
        sb6.append(this.f211268f);
        sb6.append(",");
        sb6.append(this.f211269g);
        sb6.append(",");
        sb6.append(this.f211270h);
        sb6.append(",");
        sb6.append(this.f211271i);
        sb6.append(",");
        sb6.append(this.f211272j);
        sb6.append(",");
        sb6.append(this.f211273k);
        sb6.append(",");
        sb6.append(this.f211274l);
        sb6.append(",");
        sb6.append(this.f211275m);
        sb6.append(",");
        sb6.append(this.f211276n);
        sb6.append(",");
        sb6.append(XWalkEnvironment.f321769c.getPackageName());
        sb6.append(",");
        sb6.append(this.f211277o);
        String string = sb6.toString();
        w3.f("KVReportForStandAloneChannel", "report:" + string);
        t0.t(26318, string);
    }
}
