package com.tencent.mm.plugin.webview.ui.tools.media;

import android.net.Uri;
import com.tencent.mm.autogen.mmdata.rpt.MPVideoLandingPageEventStruct;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class y0 {

    /* renamed from: k */
    public static final x0 f175772k = new x0(null);

    /* renamed from: b */
    public long f175774b;

    /* renamed from: c */
    public int f175775c;

    /* renamed from: d */
    public int f175776d;

    /* renamed from: f */
    public int f175778f;

    /* renamed from: g */
    public int f175779g;

    /* renamed from: h */
    public boolean f175780h;

    /* renamed from: i */
    public int f175781i;

    /* renamed from: j */
    public int f175782j;

    /* renamed from: a */
    public long f175773a = System.currentTimeMillis();

    /* renamed from: e */
    public String f175777e = "";

    public final int a() {
        int i16 = this.f175781i;
        if (i16 == 1) {
            return 4;
        }
        if (i16 == 2) {
            return 8;
        }
        if (i16 != 3) {
            return i16 != 4 ? 3 : 10;
        }
        return 9;
    }

    public final void b(rn0.g1 g1Var, int i16, int i17, int i18) {
        if (g1Var == null || this.f175782j == i16) {
            return;
        }
        this.f175782j = i16;
        if (g1Var.f347283z == -1) {
            try {
                Uri uri = Uri.parse(g1Var.f399814d);
                g1Var.f347283z = x8.U(uri.getQueryParameter("mid"), 0L);
                g1Var.A = x8.O(uri.getQueryParameter("idx"), 0);
            } catch (Exception unused) {
                g1Var.f347283z = 0L;
            }
        }
        switch (i16) {
            case 2:
            case 7:
            case 8:
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f175774b += jCurrentTimeMillis - this.f175773a;
                this.f175773a = jCurrentTimeMillis;
                break;
            case 3:
            case 4:
            case 9:
            case 10:
                this.f175773a = System.currentTimeMillis();
                break;
        }
        x0 x0Var = f175772k;
        if (i16 == 3) {
            String videoVid = g1Var.f399816f;
            kotlin.jvm.internal.o.f(videoVid, "videoVid");
            String mpUrl = g1Var.f399814d;
            kotlin.jvm.internal.o.f(mpUrl, "mpUrl");
            x0Var.e(0, videoVid, mpUrl, 141, this.f175779g, 0, i17);
        } else if (i16 == 4) {
            String videoVid2 = g1Var.f399816f;
            kotlin.jvm.internal.o.f(videoVid2, "videoVid");
            String mpUrl2 = g1Var.f399814d;
            kotlin.jvm.internal.o.f(mpUrl2, "mpUrl");
            x0Var.e(1, videoVid2, mpUrl2, 141, this.f175779g, 0, i17);
        } else if (i16 == 10) {
            String videoVid3 = g1Var.f399816f;
            kotlin.jvm.internal.o.f(videoVid3, "videoVid");
            String mpUrl3 = g1Var.f399814d;
            kotlin.jvm.internal.o.f(mpUrl3, "mpUrl");
            x0Var.e(2, videoVid3, mpUrl3, 141, this.f175779g, 0, i17);
        }
        int iH = rn0.f0.h();
        if (iH == 100) {
            iH = -1;
        }
        MPVideoLandingPageEventStruct mPVideoLandingPageEventStruct = new MPVideoLandingPageEventStruct();
        mPVideoLandingPageEventStruct.f56044e = mPVideoLandingPageEventStruct.b("BizUserName", g1Var.f399823p, true);
        mPVideoLandingPageEventStruct.f56050k = i16;
        mPVideoLandingPageEventStruct.f56048i = mPVideoLandingPageEventStruct.b("VideoId", g1Var.f399816f, true);
        mPVideoLandingPageEventStruct.f56043d = iH;
        mPVideoLandingPageEventStruct.f56045f = g1Var.f347283z;
        mPVideoLandingPageEventStruct.f56046g = g1Var.A;
        mPVideoLandingPageEventStruct.f56047h = i17;
        mPVideoLandingPageEventStruct.f56049j = g1Var.f399819i;
        mPVideoLandingPageEventStruct.f56055p = this.f175778f;
        mPVideoLandingPageEventStruct.f56056q = this.f175779g;
        mPVideoLandingPageEventStruct.f56060u = g1Var.f399820m;
        mPVideoLandingPageEventStruct.f56059t = g1Var.f399821n;
        mPVideoLandingPageEventStruct.B = i18;
        if (this.f175774b == 0 && this.f175773a != 0) {
            this.f175774b = System.currentTimeMillis() - this.f175773a;
        }
        mPVideoLandingPageEventStruct.f56052m = this.f175774b;
        mPVideoLandingPageEventStruct.f56054o = this.f175776d;
        mPVideoLandingPageEventStruct.f56051l = System.currentTimeMillis() / 1000;
        mPVideoLandingPageEventStruct.f56053n = this.f175775c;
        mPVideoLandingPageEventStruct.f56057r = mPVideoLandingPageEventStruct.b("PlayErrType", this.f175777e, true);
        mPVideoLandingPageEventStruct.f56062w = 2L;
        mPVideoLandingPageEventStruct.f56058s = this.f175780h ? 1L : 0L;
        mPVideoLandingPageEventStruct.f56063x = 1L;
        mPVideoLandingPageEventStruct.k();
        if (i16 == 1 || i16 == 2) {
            this.f175774b = 0L;
            this.f175773a = System.currentTimeMillis();
            this.f175776d = 0;
        }
    }
}
