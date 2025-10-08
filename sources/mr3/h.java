package mr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f306388a;

    /* renamed from: b, reason: collision with root package name */
    public final String f306389b;

    /* renamed from: c, reason: collision with root package name */
    public final String f306390c;

    /* renamed from: f, reason: collision with root package name */
    public int f306393f;

    /* renamed from: g, reason: collision with root package name */
    public int f306394g;

    /* renamed from: h, reason: collision with root package name */
    public int f306395h;

    /* renamed from: i, reason: collision with root package name */
    public int f306396i;

    /* renamed from: d, reason: collision with root package name */
    public String f306391d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f306392e = "";

    /* renamed from: j, reason: collision with root package name */
    public String f306397j = "";

    /* renamed from: k, reason: collision with root package name */
    public List f306398k = new ArrayList();

    public h(String str, String str2, String str3) {
        this.f306388a = str;
        this.f306389b = str2;
        this.f306390c = str3;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        SnsMethodCalculate.markEndTimeMs("getAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        return this.f306389b;
    }
}
