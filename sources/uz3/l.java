package uz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public String f377144a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f377145b = "";

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$updateLiveTag$UrlAndToken");
        String str = this.f377145b;
        SnsMethodCalculate.markEndTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$updateLiveTag$UrlAndToken");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$updateLiveTag$UrlAndToken");
        String str = this.f377144a;
        SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$updateLiveTag$UrlAndToken");
        return str;
    }

    public final void c(String str) {
        SnsMethodCalculate.markStartTimeMs("setUniqueKey", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$updateLiveTag$UrlAndToken");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f377145b = str;
        SnsMethodCalculate.markEndTimeMs("setUniqueKey", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$updateLiveTag$UrlAndToken");
    }

    public final void d(String str) {
        SnsMethodCalculate.markStartTimeMs("setUrl", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$updateLiveTag$UrlAndToken");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f377144a = str;
        SnsMethodCalculate.markEndTimeMs("setUrl", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$updateLiveTag$UrlAndToken");
    }
}
