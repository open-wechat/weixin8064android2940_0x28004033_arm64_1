package wy4;

import aw0.b3;
import aw0.h3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.VideoPlayReportStruct;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gb0.i1;
import hb0.v0;
import java.util.HashMap;
import nt0.w1;
import p53.t0;
import v55.w;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: p */
    public static long f418194p = System.currentTimeMillis();

    /* renamed from: q */
    public static int f418195q;

    /* renamed from: a */
    public final i8 f418196a;

    /* renamed from: b */
    public final String f418197b;

    /* renamed from: c */
    public final boolean f418198c;

    /* renamed from: d */
    public final int f418199d;

    /* renamed from: e */
    public long f418200e;

    /* renamed from: f */
    public long f418201f;

    /* renamed from: h */
    public final String f418203h;

    /* renamed from: i */
    public final int f418204i;

    /* renamed from: j */
    public final long f418205j;

    /* renamed from: m */
    public long f418208m;

    /* renamed from: n */
    public long f418209n;

    /* renamed from: o */
    public long f418210o;

    /* renamed from: g */
    public final VideoPlayReportStruct f418202g = new VideoPlayReportStruct();

    /* renamed from: k */
    public final HashMap f418206k = new HashMap();

    /* renamed from: l */
    public final HashMap f418207l = new HashMap();

    public p(i8 i8Var, String str, boolean z16, int i16) {
        this.f418196a = i8Var;
        this.f418197b = str;
        this.f418198c = z16;
        this.f418199d = i16;
        this.f418203h = "";
        if (i8Var != null) {
            this.f418204i = d3.A4(i8Var.V0()) ? 2 : 1;
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
            this.f418203h = strV0;
            this.f418205j = i8Var.P0();
        }
    }

    public final void a() {
        String str;
        i8 i8Var = this.f418196a;
        if (i8Var == null || (str = this.f418197b) == null) {
            return;
        }
        ((i1) ((v0) n0.c(v0.class))).getClass();
        t2 t2VarG = b3.g(str);
        if (t2VarG == null) {
            return;
        }
        h3 h3VarD = h3.f9767h.d(t2VarG.g());
        boolean z16 = i8Var.J0() == 1;
        boolean zA4 = d3.A4(i8Var.V0());
        String strV0 = i8Var.V0();
        VideoPlayReportStruct videoPlayReportStruct = this.f418202g;
        videoPlayReportStruct.f58678h = videoPlayReportStruct.b("ChatName", strV0, true);
        videoPlayReportStruct.f58677g = zA4 ? 1L : 0L;
        videoPlayReportStruct.f58684n = t2VarG.f9976m;
        bv4.m mVarC = n0.c(t0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        videoPlayReportStruct.f58676f = w6.l(t0.G5((t0) mVarC, this.f418196a, w.f378991s, this.f418197b, false, 8, null));
        if (h3VarD != null) {
            videoPlayReportStruct.f58675e = h3VarD.f9771b ? 0L : h3VarD.f9776g;
            videoPlayReportStruct.f58685o = h3VarD.f9770a;
            videoPlayReportStruct.f58674d = videoPlayReportStruct.b("FileId", this.f418198c ? h3VarD.f9773d : h3VarD.f9774e, true);
        }
        int i16 = this.f418199d;
        if (i16 == 1) {
            boolean z17 = !(t2VarG.T == 1);
            videoPlayReportStruct.f58681k = z17 ? 1L : 3L;
            if (z17) {
                t2VarG.T = 1;
                t2VarG.Z = true;
            }
        } else if (i16 == 2) {
            boolean z18 = !(t2VarG.T == 1);
            videoPlayReportStruct.f58681k = z18 ? 2L : 3L;
            if (z18) {
                t2VarG.T = 1;
                t2VarG.Z = true;
            }
        } else if (i16 == 3) {
            videoPlayReportStruct.f58681k = 4L;
        } else if (i16 == 4) {
            videoPlayReportStruct.f58681k = 5L;
        } else if (i16 == 5) {
            videoPlayReportStruct.f58681k = 6L;
        }
        if (zA4) {
            videoPlayReportStruct.f58679i = ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(i8Var.V0());
        }
        videoPlayReportStruct.f58680j = videoPlayReportStruct.b("SenderUserName", z16 ? w1.s() : t2VarG.e(), true);
        videoPlayReportStruct.k();
        b3.R(t2VarG);
    }

    public final void b() {
        this.f418200e = System.currentTimeMillis();
    }
}
