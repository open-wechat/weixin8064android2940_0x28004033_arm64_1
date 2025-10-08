package x61;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 851;
    private static final String NAME = "checkIsOpenAccessibility";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        Context context = lVar.getContext();
        Boolean bool = null;
        if (context == null) {
            m2.s("MicroMsg.AppBrand.Accessibility.ViewAccessibilityHelper", "isTalkBackAccessibilityEnabled, context is null", null);
        } else {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            if (accessibilityManager == null) {
                m2.s("MicroMsg.AppBrand.Accessibility.ViewAccessibilityHelper", "isTalkBackAccessibilityEnabled, accessibilityManager is null", null);
            } else if (accessibilityManager.isTouchExplorationEnabled()) {
                bool = Boolean.TRUE;
            } else {
                m2.j("MicroMsg.AppBrand.Accessibility.ViewAccessibilityHelper", "isTalkBackAccessibilityEnabled, isTalkBackAccessibilityEnabled: false", null);
                bool = Boolean.FALSE;
            }
        }
        if (bool == null) {
            lVar.a(i16, o("fail"));
            return;
        }
        HashMap map = new HashMap();
        map.put("open", bool);
        lVar.a(i16, r("ok", map));
    }
}
