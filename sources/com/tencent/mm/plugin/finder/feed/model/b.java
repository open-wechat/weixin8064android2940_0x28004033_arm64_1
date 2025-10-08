package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class b extends com.tencent.mm.plugin.finder.feed.model.internal.a {

    /* renamed from: d */
    public final long f101841d;

    /* renamed from: e */
    public final String f101842e;

    /* renamed from: f */
    public final int f101843f;

    /* renamed from: g */
    public final long f101844g;

    /* renamed from: h */
    public final String f101845h;

    /* renamed from: i */
    public final String f101846i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, lf0.g data) {
        super(j16);
        kotlin.jvm.internal.o.g(data, "data");
        this.f101841d = j16;
        this.f101842e = "";
        this.f101845h = "";
        this.f101846i = "";
        String strOptString = data.optString("url");
        this.f101842e = strOptString;
        int iOptInt = data.optInt("ad_type");
        this.f101843f = iOptInt;
        String strOptString2 = data.optString("uxinfo");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f101845h = strOptString2;
        long jOptLong = data.optLong("canvas_id");
        this.f101844g = jOptLong;
        int iOptInt2 = data.optInt("canvas_type");
        String strOptString3 = data.optString("button_title");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        this.f101846i = strOptString3;
        com.tencent.mm.sdk.platformtools.m2.j("AdSnsCache", "data:" + data + " url :" + strOptString + " type :" + iOptInt + " canvasId:" + jOptLong + " canvasType:" + iOptInt2 + " buttonTitle:" + strOptString3 + " uxInfo:" + strOptString2, null);
    }

    public String toString() {
        return "AdSnsCache id:" + ah0.v.t(this.f101841d) + " type:" + this.f101843f + " canvasId:" + this.f101844g + " url:" + this.f101842e;
    }
}
