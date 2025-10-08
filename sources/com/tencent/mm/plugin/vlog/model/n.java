package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.c40;

/* loaded from: classes13.dex */
public final class n implements f0 {

    /* renamed from: o */
    public static final /* synthetic */ int f165610o = 0;

    /* renamed from: c */
    public int f165613c;

    /* renamed from: g */
    public int f165617g;

    /* renamed from: i */
    public boolean f165619i;

    /* renamed from: j */
    public VideoTransPara f165620j;

    /* renamed from: k */
    public di5.l f165621k;

    /* renamed from: l */
    public di5.l f165622l;

    /* renamed from: m */
    public l65.w f165623m;

    /* renamed from: n */
    public boolean f165624n;

    /* renamed from: a */
    public int f165611a = 1;

    /* renamed from: b */
    public boolean f165612b = true;

    /* renamed from: d */
    public boolean f165614d = true;

    /* renamed from: e */
    public final cb4.e f165615e = new cb4.e(false, false, 3, null);

    /* renamed from: f */
    public final db4.b f165616f = new db4.b(false, false, null);

    /* renamed from: h */
    public final LinkedList f165618h = new LinkedList();

    static {
        new LinkedList();
    }

    public final boolean c(boolean z16) {
        boolean z17 = false;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_soft_encode_audio_enable, false)) {
            m2.j("MicroMsg.CompositionExporter", "exportImpl: audio soft enable", null);
            z17 = true;
        }
        if (!z17 && z16) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_soft_encode_audio_fallback, true)) {
                m2.j("MicroMsg.CompositionExporter", "exportImpl: audio soft fallback", null);
                return true;
            }
        }
        return z17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:441:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x08ac A[PHI: r44
  0x08ac: PHI (r44v3 java.lang.String) = (r44v0 java.lang.String), (r44v1 java.lang.String) binds: [B:722:0x08aa, B:812:0x08ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:724:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x090a  */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.tencent.mm.plugin.vlog.model.l, di5.q] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r2v132 */
    /* JADX WARN: Type inference failed for: r2v133 */
    /* JADX WARN: Type inference failed for: r2v164 */
    /* JADX WARN: Type inference failed for: r47v0, types: [di5.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v27, types: [l65.w] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v90 */
    /* JADX WARN: Type inference failed for: r7v91 */
    /* JADX WARN: Type inference failed for: r7v92 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public float d(wq4.c40 r46, di5.l r47) {
        /*
            Method dump skipped, instructions count: 2676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.model.n.d(wq4.c40, di5.l):float");
    }

    public String e(c40 c40Var) {
        kotlin.jvm.internal.o.g(c40Var, "<this>");
        String str = c40Var.f396138s;
        if (str != null) {
            return str;
        }
        String outputPath = c40Var.f396131i.f397054d;
        kotlin.jvm.internal.o.f(outputPath, "outputPath");
        return outputPath;
    }

    public final void f(h1 h1Var, String outputPath, boolean z16) {
        int i16;
        int i17;
        ArrayList arrayList = h1Var.f165526c;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((i1) next).f165546b == 2) {
                arrayList2.add(next);
            }
        }
        ArrayList<String> arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((i1) it5.next()).f165545a);
        }
        mb4.a aVar = mb4.a.f303760a;
        int size = arrayList.size();
        boolean z17 = arrayList3.size() < arrayList.size();
        m2.j("MicroMsg.MultiMediaIDKeyStat", "markMuxTrackCount, count:" + size + ", videoAndImage:" + z17, null);
        if (z17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 2L, 1L);
        }
        if (size <= 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 3L, 1L);
        } else if (2 <= size && size < 4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 4L, 1L);
        } else if (4 <= size && size < 6) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 5L, 1L);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 6L, 1L);
        }
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        m2.j("MicroMsg.MultiMediaIDKeyStat", "startMux, pathList:" + arrayList3 + ", outputPath:" + outputPath + ", softEncode:" + z16, null);
        if (!arrayList3.isEmpty()) {
            r4 r4Var = mb4.a.f303761b;
            int i18 = r4Var.getInt(outputPath, 0);
            int i19 = mb4.a.f303762c;
            if (i18 == i19) {
                m2.j("MicroMsg.MultiMediaIDKeyStat", "check mux may be resume from previous error", null);
                r4Var.putInt(outputPath, mb4.a.f303763d);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 99L, 1L);
            } else {
                r4Var.putInt(outputPath, i19);
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1371L, 0L, 1L);
            if (z16) {
                g0Var.B(1371L, 139L, 1L);
            }
            g0Var.B(1371L, 8L, arrayList3.size());
            g0Var.B(1371L, 9L, 1L);
            for (String str : arrayList3) {
                if (!w6.k(str)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1372L, 1L, 0L);
                }
                e80.x0 x0VarB = MultiMediaVideoChecker.f147146a.b(str);
                m2.j("MicroMsg.MultiMediaIDKeyStat", "startMux, videoInfo:" + x0VarB, null);
                if (x0VarB != null && (i16 = x0VarB.f219710a) > 0 && (i17 = x0VarB.f219711b) > 0) {
                    float f16 = x0VarB.f219712c;
                    if (f16 > 0.0f) {
                        if (x0VarB.f219716g) {
                            m2.j("MicroMsg.MultiMediaIDKeyStat", "video is h265 path:".concat(str), null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 25L, 1L);
                        }
                        if (i16 >= 2000 || i17 >= 2000) {
                            m2.j("MicroMsg.MultiMediaIDKeyStat", "video high resolution:[" + i16 + ", " + i17 + "], path:" + str, null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 26L, 1L);
                        }
                        if (f16 >= 40.0f) {
                            m2.j("MicroMsg.MultiMediaIDKeyStat", "video high fps:" + f16 + ", path:" + str, null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 27L, 1L);
                        }
                        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var2.B(1371L, 12L, (long) f16);
                        g0Var2.B(1371L, 13L, 1L);
                    }
                }
                if (x0VarB == null) {
                    m2.j("MicroMsg.MultiMediaIDKeyStat", "cannot get videoInfo path:".concat(str), null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1372L, 0L, 1L);
                } else if (x0VarB.f219710a <= 0 || x0VarB.f219711b <= 0) {
                    m2.j("MicroMsg.MultiMediaIDKeyStat", "cannot get video width/height path:".concat(str), null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1372L, 2L, 1L);
                } else if (x0VarB.f219712c <= 0.0f) {
                    m2.j("MicroMsg.MultiMediaIDKeyStat", "cannot get video fps path:".concat(str), null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1372L, 3L, 1L);
                }
            }
        }
    }

    public int g(int i16, int i17) {
        if (i16 <= i17) {
            return i17;
        }
        Integer numValueOf = Integer.valueOf((i17 - 1) & i16);
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return i16;
        }
        int iIntValue = numValueOf.intValue();
        return iIntValue * 2 > i17 ? (i16 - iIntValue) + i17 : i16 - iIntValue;
    }

    public void h(boolean z16, VideoTransPara videoTransPara) {
        kotlin.jvm.internal.o.g(videoTransPara, "videoTransPara");
        this.f165619i = z16;
        this.f165620j = videoTransPara;
    }
}
