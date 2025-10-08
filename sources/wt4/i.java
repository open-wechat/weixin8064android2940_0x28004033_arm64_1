package wt4;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.core.provider.Provider;
import di5.l;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.z;
import xc3.q;

/* loaded from: classes6.dex */
public final class i extends Provider {

    /* renamed from: a */
    public static final i f417241a = new i();

    public static final q a(i iVar, View view, MMBaseAccessibilityConfig mMBaseAccessibilityConfig) {
        iVar.getClass();
        Map<Integer, l> map = mMBaseAccessibilityConfig.getSecurityCheckViewMap$plugin_autoaccessibility_release().get(Integer.valueOf(view.getId()));
        if (map == null) {
            return null;
        }
        View viewFindRoot$plugin_autoaccessibility_release = mMBaseAccessibilityConfig.findRoot$plugin_autoaccessibility_release(view, n0.Q0(map.keySet()));
        l lVar = map.get(viewFindRoot$plugin_autoaccessibility_release != null ? Integer.valueOf(viewFindRoot$plugin_autoaccessibility_release.getId()) : null);
        if (lVar == null) {
            lVar = map.get(iVar.getLayoutId(view));
        }
        if (lVar != null) {
            return (q) lVar.invoke(view);
        }
        return null;
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealOnAction(View view, int i16, Bundle bundle) {
        o.g(view, "view");
        if (i16 != 16) {
            return;
        }
        getConfig(view, new f(view));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealOnTouchEvent(View view, MotionEvent event) {
        o.g(view, "view");
        o.g(event, "event");
        if (event.getAction() == 0 || event.getAction() == 1) {
            getConfig(view, new g(view, event));
        }
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 24;
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public boolean needDelegateTouch(View view) {
        o.g(view, "view");
        return getConfig(view, new h(view));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public boolean onInterceptTouchEvent(View v16, MotionEvent motionEvent, StackTraceElement[] stacks) {
        o.g(v16, "v");
        o.g(motionEvent, "motionEvent");
        o.g(stacks, "stacks");
        int i16 = e.f417236h1;
        e eVar = (e) bv4.n0.c(e.class);
        return eVar != null && eVar.isEvilTraces(z.u0(stacks));
    }
}
