package mr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public int f306402d;

    /* renamed from: e, reason: collision with root package name */
    public int f306403e;

    /* renamed from: a, reason: collision with root package name */
    public String f306399a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f306400b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f306401c = "";

    /* renamed from: f, reason: collision with root package name */
    public String f306404f = "";

    /* renamed from: g, reason: collision with root package name */
    public List f306405g = new ArrayList();

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        String str = this.f306399a;
        SnsMethodCalculate.markEndTimeMs("getAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        String str = this.f306400b;
        SnsMethodCalculate.markEndTimeMs("getAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        return str;
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        String str = this.f306401c;
        SnsMethodCalculate.markEndTimeMs("getBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        return str;
    }
}
