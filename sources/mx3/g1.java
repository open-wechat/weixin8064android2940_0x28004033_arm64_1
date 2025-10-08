package mx3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.net.URLEncoder;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class g1 {

    /* renamed from: a, reason: collision with root package name */
    public String f307538a;

    /* renamed from: b, reason: collision with root package name */
    public String f307539b;

    /* renamed from: c, reason: collision with root package name */
    public int f307540c;

    /* renamed from: d, reason: collision with root package name */
    public int f307541d;

    /* renamed from: e, reason: collision with root package name */
    public int f307542e;

    /* renamed from: f, reason: collision with root package name */
    public int f307543f;

    /* renamed from: g, reason: collision with root package name */
    public int f307544g;

    /* renamed from: h, reason: collision with root package name */
    public int f307545h;

    /* renamed from: i, reason: collision with root package name */
    public int f307546i;

    /* renamed from: j, reason: collision with root package name */
    public int f307547j;

    /* renamed from: k, reason: collision with root package name */
    public int f307548k;

    /* renamed from: l, reason: collision with root package name */
    public int f307549l;

    /* renamed from: m, reason: collision with root package name */
    public String f307550m;

    /* renamed from: n, reason: collision with root package name */
    public String f307551n;

    /* renamed from: o, reason: collision with root package name */
    public String f307552o;

    /* renamed from: r, reason: collision with root package name */
    public int f307555r;

    /* renamed from: s, reason: collision with root package name */
    public String f307556s;

    /* renamed from: t, reason: collision with root package name */
    public long f307557t;

    /* renamed from: p, reason: collision with root package name */
    public String f307553p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f307554q = "";

    /* renamed from: u, reason: collision with root package name */
    public final JSONArray f307558u = new JSONArray();

    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("appendExtra", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        if (!TextUtils.isEmpty(str)) {
            if (this.f307553p.length() > 0) {
                this.f307553p += "&";
            }
            this.f307553p += URLEncoder.encode(str);
        }
        SnsMethodCalculate.markEndTimeMs("appendExtra", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
    }
}
