package aw4;

import bv4.n0;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.autogen.mmdata.rpt.UniformResourceReportStruct;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;
import hi5.e;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import y20.l;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f10191a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final g f10192b = h.a(a.f10190d);

    public final int a(long j16) {
        if (j16 > 0) {
            return (int) (System.currentTimeMillis() - j16);
        }
        return 0;
    }

    public final void b(String str, String str2, int i16, int i17, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene, int i18, int i19, int i26, int i27, float f16) {
        if (((f16 > 1.0f ? 1 : (f16 == 1.0f ? 0 : -1)) == 0) || f16 > ((e) ((n) f10192b).getValue()).b()) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            int i28 = w4.i(a3.f181960a);
            UniformResourceReportStruct uniformResourceReportStruct = new UniformResourceReportStruct();
            uniformResourceReportStruct.f58466d = uniformResourceReportStruct.b("ProjectId", str, true);
            uniformResourceReportStruct.f58467e = uniformResourceReportStruct.b("ResourceName", str2, true);
            uniformResourceReportStruct.f58468f = i16;
            uniformResourceReportStruct.f58469g = uDRConstants$UDRResourceScene.getValue();
            uniformResourceReportStruct.f58470h = i18;
            uniformResourceReportStruct.f58471i = i19;
            uniformResourceReportStruct.f58472j = i26;
            uniformResourceReportStruct.f58473k = i27;
            uniformResourceReportStruct.f58474l = jCurrentTimeMillis;
            uniformResourceReportStruct.f58475m = i28;
            uniformResourceReportStruct.f58476n = i17;
            uniformResourceReportStruct.k();
            m2.j("30863_kvReport", "projectId:" + str + ",resourceName:" + str2 + ",version:" + i16 + ",scene:" + uDRConstants$UDRResourceScene.getValue() + ",state:" + i18 + ",errNo:" + i19 + ",errCode:" + i26 + ",duration:" + i27 + ",reportTime:" + jCurrentTimeMillis + ",netWorkState:" + i28, null);
        }
    }

    public final void c(String projectId, String name, int i16, int i17, UDRConstants$UDRResourceScene scene, int i18, int i19, int i26, long j16, float f16) {
        o.g(projectId, "projectId");
        o.g(name, "name");
        o.g(scene, "scene");
        b(projectId, name, i16, i17, scene, i18, i19, i26, a(j16), f16);
    }

    public final void d(String projectId, Map map, UDRConstants$UDRResourceScene scene, int i16, int i17, int i18, long j16) {
        y20.o oVar;
        Map map2;
        o.g(projectId, "projectId");
        o.g(scene, "scene");
        int iA = a(j16);
        if (map == null || (oVar = (y20.o) map.get(projectId)) == null || (map2 = oVar.f428775c) == null || !(!map2.isEmpty())) {
            float fFa = ((v0) ((c0) n0.c(c0.class))).fa(projectId, LiteAppCenter.FRAMEWORK_TYPE_BASE);
            b(projectId, FlattProperty.PROC_ALL, 0, 0, scene, i16, i17, i18, iA, fFa <= 0.0f ? 0.01f : fFa);
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            float fFa2 = ((v0) ((c0) n0.c(c0.class))).fa(projectId, (String) entry.getKey());
            f10191a.b(projectId, (String) entry.getKey(), ((Number) entry.getValue()).intValue(), ((Number) entry.getValue()).intValue(), scene, i16, i17, i18, iA, fFa2 <= 0.0f ? 0.01f : fFa2);
        }
    }

    public final void e(l lVar, int i16, int i17, int i18, long j16, float f16) {
        if (lVar != null) {
            b bVar = f10191a;
            oy2.b bVar2 = (oy2.b) lVar;
            String strR0 = bVar2.R0();
            String strV0 = bVar2.V0();
            int i19 = bVar2.field_resourceVersion;
            bVar.b(strR0, strV0, i19, i19, UDRConstants$UDRResourceScene.Download, i16, i17, i18, bVar.a(j16), f16);
        }
    }

    public final void f(l lVar, int i16, int i17, int i18, long j16, float f16) {
        if (lVar != null) {
            b bVar = f10191a;
            oy2.b bVar2 = (oy2.b) lVar;
            String strR0 = bVar2.R0();
            String strV0 = bVar2.V0();
            int i19 = bVar2.field_resourceVersion;
            bVar.b(strR0, strV0, i19, i19, UDRConstants$UDRResourceScene.Update, i16, i17, i18, bVar.a(j16), f16);
        }
    }
}
