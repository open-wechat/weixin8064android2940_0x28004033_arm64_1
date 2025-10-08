package wy4;

import aw0.b3;
import aw0.h3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.VideoDownloadReporterStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import gb0.i1;
import hb0.v0;
import r53.i3;
import rg0.j1;
import yy0.t1;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f418193a = new o();

    public final void a(i8 i8Var, String str, boolean z16, long j16) {
        if (i8Var == null || str == null) {
            return;
        }
        ((i1) ((v0) n0.c(v0.class))).getClass();
        t2 t2VarG = b3.g(str);
        if (t2VarG == null) {
            return;
        }
        h3 h3VarD = h3.f9767h.d(t2VarG.g());
        VideoDownloadReporterStruct videoDownloadReporterStruct = new VideoDownloadReporterStruct();
        if (h3VarD != null) {
            videoDownloadReporterStruct.f58668g = h3VarD.f9770a;
            videoDownloadReporterStruct.f58667f = videoDownloadReporterStruct.b("FildID", z16 ? h3VarD.f9773d : h3VarD.f9774e, true);
            videoDownloadReporterStruct.f58672k = z16 ? h3VarD.f9776g : t2VarG.f9969f;
            videoDownloadReporterStruct.f58665d = !t1.b(h3VarD.f9773d) ? 1 : 0;
        }
        boolean zA4 = d3.A4(i8Var.V0());
        videoDownloadReporterStruct.f58670i = videoDownloadReporterStruct.b("ChatName", ((u1) ((i3) j1.s(i3.class))).fa().n(i8Var.V0(), true).l2(), true);
        videoDownloadReporterStruct.f58669h = zA4 ? 1 : 0;
        if (zA4) {
            videoDownloadReporterStruct.f58671j = ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(i8Var.V0());
        }
        videoDownloadReporterStruct.f58666e = z16 ? 1 : 0;
        videoDownloadReporterStruct.f58673l = j16;
        videoDownloadReporterStruct.k();
    }
}
