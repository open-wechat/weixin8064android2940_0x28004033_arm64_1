package as0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.wxmm.v2helper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import ph5.b1;
import ph5.c1;
import ph5.n0;

/* loaded from: classes6.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a0 f8839a = new a0();

    /* renamed from: b, reason: collision with root package name */
    public static final r4 f8840b = r4.H("MaasAutoFallbackOutputSizeConfig");

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f8841c = oh5.h.a(z.f8910d);

    /* renamed from: d, reason: collision with root package name */
    public static final Map f8842d;

    /* renamed from: e, reason: collision with root package name */
    public static final Map f8843e;

    static {
        yf.c cVar = yf.c.DIMENSION_LEVEL_360;
        oh5.l lVar = new oh5.l(0, 144);
        yf.c cVar2 = yf.c.DIMENSION_LEVEL_360;
        oh5.l lVar2 = new oh5.l(1, 224);
        yf.c cVar3 = yf.c.DIMENSION_LEVEL_360;
        oh5.l lVar3 = new oh5.l(2, Integer.valueOf(v2helper.VOIP_ENC_HEIGHT_LV1));
        yf.c cVar4 = yf.c.DIMENSION_LEVEL_360;
        oh5.l lVar4 = new oh5.l(3, 480);
        yf.c cVar5 = yf.c.DIMENSION_LEVEL_360;
        oh5.l lVar5 = new oh5.l(4, Integer.valueOf(TAVPlayer.VIDEO_PLAYER_WIDTH));
        yf.c cVar6 = yf.c.DIMENSION_LEVEL_360;
        oh5.l lVar6 = new oh5.l(5, Integer.valueOf(TAVExporter.VIDEO_EXPORT_WIDTH));
        yf.c cVar7 = yf.c.DIMENSION_LEVEL_360;
        oh5.l lVar7 = new oh5.l(6, 1080);
        yf.c cVar8 = yf.c.DIMENSION_LEVEL_360;
        oh5.l lVar8 = new oh5.l(7, 1440);
        yf.c cVar9 = yf.c.DIMENSION_LEVEL_360;
        Map mapJ = c1.j(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, new oh5.l(8, 2160));
        f8842d = mapJ;
        Set<Map.Entry> setEntrySet = mapJ.entrySet();
        int iC = b1.c(ph5.d0.q(setEntrySet, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), Integer.valueOf(((Number) entry.getKey()).intValue()));
        }
        f8843e = linkedHashMap;
        n0.Q0(f8842d.values());
    }

    public final int a(yf.c cVar) {
        Integer num;
        Map map = f8842d;
        if (!map.containsKey(Integer.valueOf(cVar.f435278d)) || (num = (Integer) map.get(Integer.valueOf(cVar.f435278d))) == null) {
            return -1;
        }
        return num.intValue();
    }

    public final void b(yf.c dimension) {
        kotlin.jvm.internal.o.g(dimension, "dimension");
        if (((Boolean) ((oh5.n) f8841c).getValue()).booleanValue()) {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_maas_autofallback_dimension_threshold, TAVExporter.VIDEO_EXPORT_WIDTH);
            int iA = a(dimension);
            if (iA >= iSa) {
                yf.c cVar = yf.c.DIMENSION_LEVEL_360;
                int i16 = dimension.f435278d;
                int iA2 = a(i16 == 7 ? yf.c.DIMENSION_LEVEL_1080 : i16 == 6 ? yf.c.DIMENSION_LEVEL_720 : yf.c.DIMENSION_LEVEL_540);
                f8840b.x("KeyMassAutoFallbackOutputSize", iA2);
                m2.j("MicroMsg.MaasExportAutoFallback", "markExportFailed fallbackDimensionThreshold:" + iSa + ", size:" + iA + ", fallbackSize:" + iA2, null);
            }
        }
    }
}
