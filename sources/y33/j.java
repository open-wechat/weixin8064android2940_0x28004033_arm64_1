package y33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$ActionType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$EventType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$RoleType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$MagicPkgScene;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$PerformanceScene;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$TimeCostScene;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j implements i {

    /* renamed from: e */
    public static final j f429387e = new j();

    /* renamed from: d */
    public final /* synthetic */ i f429388d = (i) n0.c(i.class);

    @Override // y33.i
    public boolean Da() {
        return this.f429388d.Da();
    }

    @Override // y33.i
    public void N5(String sessionId, String bizName, IMagicBrushMonitor$TimeCostScene scene, long j16, String extras, float f16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(extras, "extras");
        this.f429388d.N5(sessionId, bizName, scene, j16, extras, f16);
    }

    @Override // y33.i
    public boolean ah(float f16) {
        return this.f429388d.ah(f16);
    }

    @Override // y33.i
    public boolean l7() {
        return this.f429388d.l7();
    }

    @Override // y33.i
    public void m5(String bizName, String type, String content, String extras, float f16) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(extras, "extras");
        this.f429388d.m5(bizName, type, content, extras, f16);
    }

    @Override // y33.i
    public void o9(String sessionId, String bizName, String cardName, IMagicBrushMonitor$PerformanceScene scene, long j16, List list, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(cardName, "cardName");
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f429388d.o9(sessionId, bizName, cardName, scene, j16, list, jSONObject);
    }

    @Override // y33.i
    public void oa(String bizName, int i16, long j16, String clickId, IMagicBrushClickEnumExt$RoleType role, IMagicBrushClickEnumExt$EventType eventType, IMagicBrushClickEnumExt$ActionType action, int i17, int i18, String extraInfo, String cardName) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(clickId, "clickId");
        kotlin.jvm.internal.o.g(role, "role");
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(extraInfo, "extraInfo");
        kotlin.jvm.internal.o.g(cardName, "cardName");
        this.f429388d.oa(bizName, i16, j16, clickId, role, eventType, action, i17, i18, extraInfo, cardName);
    }

    @Override // y33.i
    public void pf(String str, String str2, String str3, String str4, int i16, IMagicBrushMonitor$MagicPkgScene scene, int i17, int i18) {
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f429388d.pf(str, str2, str3, str4, i16, scene, i17, i18);
    }

    @Override // y33.i
    public void xb(String key, int i16, String str, float f16) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f429388d.xb(key, i16, str, f16);
    }
}
