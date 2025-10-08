package aw0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class r0 implements dm.k {

    /* renamed from: d */
    public final /* synthetic */ t0 f9917d;

    public r0(t0 t0Var) {
        this.f9917d = t0Var;
    }

    @Override // dm.k
    public void y(String str, dm.g gVar) {
        boolean z16 = false;
        t0 t0Var = this.f9917d;
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetScenePreloadVideoFake", "%s onPreload completed but sceneResult is null", Integer.valueOf(t0Var.hashCode()));
            s0 s0Var = t0Var.f9955r;
            if (s0Var != null) {
                s0Var.a(t0Var, false, 0, 0);
                return;
            }
            return;
        }
        int i16 = (int) gVar.field_recvedBytes;
        int i17 = (int) gVar.field_fileLength;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePreloadVideoFake", "%d onPreload Completed [%s] videoInfoName[%s] [%d, %d] videoFormat[%d]", Integer.valueOf(t0Var.hashCode()), str, t0Var.f9943f, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(gVar.field_videoFormat));
        if (i16 > 0 && i17 > 0) {
            t0Var.f9948k = t0Var.g(t0Var.f9943f, i16, true);
        }
        s0 s0Var2 = t0Var.f9955r;
        if (s0Var2 != null) {
            if (i16 > 0 && i17 > 0) {
                z16 = true;
            }
            s0Var2.a(t0Var, z16, i16, i17);
        }
        t0Var.f9947j = x8.i1();
        t0Var.d(gVar.a(), gVar);
        if (!t0Var.f9938a) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 143L, 1L, false);
            return;
        }
        fs4.o preloadData = t0Var.f9953p;
        if (preloadData != null) {
            kotlin.jvm.internal.o.g(preloadData, "preloadData");
            ((bf3.e) ((jp1.s) bv4.n0.c(jp1.s.class))).ga(3L, preloadData.f233266a, preloadData.f233267b, 0L, preloadData.f233269d, preloadData.f233270e, preloadData.f233274i);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(354L, 142L, 1L, false);
        if (t0Var.f9949l == 1) {
            g0Var.idkeyStat(354L, 123L, 1L, false);
        } else {
            g0Var.idkeyStat(354L, 124L, 1L, false);
        }
        g0Var.idkeyStat(354L, gVar.field_videoFormat + 240, 1L, false);
    }
}
