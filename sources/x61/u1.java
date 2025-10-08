package x61;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class u1 implements s1 {
    @Override // x61.o
    /* renamed from: b */
    public Map a(String type, com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(component, "component");
        HashMap map = new HashMap();
        map.put("pixelRatio", Float.valueOf(zc1.z.f()));
        int[] iArrA = u4.a(component);
        int i16 = 0;
        int i17 = iArrA[0];
        int i18 = iArrA[1];
        map.put("screenWidth", Integer.valueOf(zc1.z.e(i17)));
        map.put("screenHeight", Integer.valueOf(zc1.z.e(i18)));
        f0.G(map, component, i17, i18);
        map.put("statusBarHeight", Integer.valueOf(zc1.z.e(f0.E(component))));
        int[] iArrB = u4.b(component);
        int i19 = iArrB[0];
        int i26 = iArrB[1];
        map.put("windowWidth", Integer.valueOf(zc1.z.e(i19)));
        map.put("windowHeight", Integer.valueOf(zc1.z.e(i26)));
        try {
            int[] iArr = new int[2];
            p5 p5VarA = pf.a(component);
            FrameLayout frameLayout = p5VarA == null ? null : p5VarA.I;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(iArr);
                i16 = iArr[1];
            }
            map.put("screenTop", Integer.valueOf(zc1.z.e(i16)));
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.GetSystemInfoNewLU", e16.getMessage(), null);
        }
        c(component, map);
        return map;
    }

    public void c(com.tencent.mm.plugin.appbrand.y component, Map outRes) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(outRes, "outRes");
    }
}
