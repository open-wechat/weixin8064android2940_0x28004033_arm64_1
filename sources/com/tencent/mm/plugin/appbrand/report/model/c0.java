package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.appbrand.jsapi.media.c3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes8.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public String f82836d;

    /* renamed from: e */
    public String f82837e;

    /* renamed from: f */
    public String f82838f;

    /* renamed from: g */
    public String f82839g;

    /* renamed from: h */
    public int f82840h;

    /* renamed from: i */
    public long f82841i;

    /* renamed from: m */
    public String f82842m;

    public c0(z zVar) {
    }

    public final String a(lf0.c cVar) {
        lf0.g gVar = new lf0.g();
        try {
            String str = this.f82838f;
            if (((str.hashCode() == -1701611132 && str.equals(c3.NAME)) ? (char) 0 : '\uffff') == 0) {
                gVar.h("sizeType", cVar.optString("sizeType"));
            }
        } catch (lf0.f e16) {
            m2.n("MicroMsg.AppBrand.JsApiInvokeReportProtocol", e16, "get keyParam error!", new Object[0]);
        }
        try {
            return URLEncoder.encode(gVar.toString(), rv.f32703b);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:305:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:399:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1051
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.model.c0.run():void");
    }
}
