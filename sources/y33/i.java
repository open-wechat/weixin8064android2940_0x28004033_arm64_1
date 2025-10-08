package y33;

import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$ActionType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$EventType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$RoleType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$MagicPkgScene;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$PerformanceScene;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$TimeCostScene;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface i extends bv4.m {
    static /* synthetic */ void H9(i iVar, String str, String str2, IMagicBrushMonitor$TimeCostScene iMagicBrushMonitor$TimeCostScene, long j16, String str3, float f16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: timeCostReport");
        }
        iVar.N5(str, str2, iMagicBrushMonitor$TimeCostScene, j16, (i16 & 16) != 0 ? "" : str3, (i16 & 32) != 0 ? 1.0f : f16);
    }

    static /* synthetic */ void J7(i iVar, String str, int i16, String str2, float f16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: kvReport");
        }
        if ((i17 & 4) != 0) {
            str2 = null;
        }
        if ((i17 & 8) != 0) {
            f16 = 0.01f;
        }
        iVar.xb(str, i16, str2, f16);
    }

    static /* synthetic */ void K8(i iVar, String str, String str2, String str3, IMagicBrushMonitor$PerformanceScene iMagicBrushMonitor$PerformanceScene, long j16, List list, JSONObject jSONObject, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performanceReport");
        }
        iVar.o9(str, str2, str3, iMagicBrushMonitor$PerformanceScene, j16, (i16 & 32) != 0 ? null : list, (i16 & 64) != 0 ? null : jSONObject);
    }

    static /* synthetic */ void L7(i iVar, String str, int i16, long j16, String str2, IMagicBrushClickEnumExt$RoleType iMagicBrushClickEnumExt$RoleType, IMagicBrushClickEnumExt$EventType iMagicBrushClickEnumExt$EventType, IMagicBrushClickEnumExt$ActionType iMagicBrushClickEnumExt$ActionType, int i17, int i18, String str3, String str4, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: magicClickReport");
        }
        iVar.oa(str, (i19 & 2) != 0 ? 0 : i16, j16, str2, iMagicBrushClickEnumExt$RoleType, iMagicBrushClickEnumExt$EventType, iMagicBrushClickEnumExt$ActionType, (i19 & 128) != 0 ? 0 : i17, (i19 & 256) != 0 ? 0 : i18, (i19 & 512) != 0 ? "" : str3, (i19 & 1024) != 0 ? "" : str4);
    }

    static /* synthetic */ void Lb(i iVar, String str, String str2, String str3, String str4, float f16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runtimeReport");
        }
        if ((i16 & 8) != 0) {
            str4 = "";
        }
        String str5 = str4;
        if ((i16 & 16) != 0) {
            f16 = 0.01f;
        }
        iVar.m5(str, str2, str3, str5, f16);
    }

    boolean Da();

    void N5(String str, String str2, IMagicBrushMonitor$TimeCostScene iMagicBrushMonitor$TimeCostScene, long j16, String str3, float f16);

    boolean ah(float f16);

    boolean l7();

    void m5(String str, String str2, String str3, String str4, float f16);

    void o9(String str, String str2, String str3, IMagicBrushMonitor$PerformanceScene iMagicBrushMonitor$PerformanceScene, long j16, List list, JSONObject jSONObject);

    void oa(String str, int i16, long j16, String str2, IMagicBrushClickEnumExt$RoleType iMagicBrushClickEnumExt$RoleType, IMagicBrushClickEnumExt$EventType iMagicBrushClickEnumExt$EventType, IMagicBrushClickEnumExt$ActionType iMagicBrushClickEnumExt$ActionType, int i17, int i18, String str3, String str4);

    void pf(String str, String str2, String str3, String str4, int i16, IMagicBrushMonitor$MagicPkgScene iMagicBrushMonitor$MagicPkgScene, int i17, int i18);

    void xb(String str, int i16, String str2, float f16);
}
