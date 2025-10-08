package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nx3.n0;

/* loaded from: classes4.dex */
public final class l extends n0 {
    public int C;
    public int D;
    public int E;
    public int F;
    public String G = "";
    public String H = "";
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public String f339572J = "";
    public final String K = "";
    public final String L = "";
    public long M;
    public boolean N;

    public final String B() {
        SnsMethodCalculate.markStartTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        String str = this.H;
        SnsMethodCalculate.markEndTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        return str;
    }

    public final int C() {
        SnsMethodCalculate.markStartTimeMs("getAdType", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        int i16 = this.F;
        SnsMethodCalculate.markEndTimeMs("getAdType", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        return i16;
    }

    public final String D() {
        SnsMethodCalculate.markStartTimeMs("getDynamicCanvasInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        String str = this.f315197z;
        if (str == null) {
            str = "";
        }
        SnsMethodCalculate.markEndTimeMs("getDynamicCanvasInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        return str;
    }

    public final int E() {
        SnsMethodCalculate.markStartTimeMs("getHalfScreenPresentationStyle", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        int i16 = this.E;
        SnsMethodCalculate.markEndTimeMs("getHalfScreenPresentationStyle", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        return i16;
    }

    public final String F() {
        SnsMethodCalculate.markStartTimeMs("getPageKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        String str = this.I;
        SnsMethodCalculate.markEndTimeMs("getPageKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        return str;
    }

    public final void G(String str) {
        SnsMethodCalculate.markStartTimeMs("setAdCanvasExtXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.G = str;
        SnsMethodCalculate.markEndTimeMs("setAdCanvasExtXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
    }

    public final void H(int i16) {
        SnsMethodCalculate.markStartTimeMs("setAdType", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        this.F = i16;
        SnsMethodCalculate.markEndTimeMs("setAdType", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
    }

    public final void I(String value) {
        SnsMethodCalculate.markStartTimeMs("setDynamicCanvasInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        kotlin.jvm.internal.o.g(value, "value");
        this.f315197z = value;
        SnsMethodCalculate.markEndTimeMs("setDynamicCanvasInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
    }

    public final void J(String snsId) {
        SnsMethodCalculate.markStartTimeMs("setRawSnsId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        this.f315184m = snsId;
        SnsMethodCalculate.markEndTimeMs("setRawSnsId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
    }
}
