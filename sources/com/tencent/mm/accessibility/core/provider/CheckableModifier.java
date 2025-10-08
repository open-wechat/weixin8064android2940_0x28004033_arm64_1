package com.tencent.mm.accessibility.core.provider;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.uitl.AccUtil;
import di5.p;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.l;
import ph5.n0;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/CheckableModifier;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Landroid/view/View;", "view", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "Loh5/f0;", "dealNodeInfo", "Landroid/view/accessibility/AccessibilityEvent;", "event", "dealAccEvent", "", "getAuthority", "", "TAG", "Ljava/lang/String;", "", "CLEAR_DELAY_TIME", "J", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "clearTask", "Ljava/lang/Runnable;", "hoverViewId", "I", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class CheckableModifier extends Provider {
    public static final int $stable;
    private static final long CLEAR_DELAY_TIME = 500;
    public static final CheckableModifier INSTANCE;
    public static final String TAG = "MicroMsg.Acc.CheckableModifier";
    private static final Runnable clearTask;
    private static final Handler handler;
    private static int hoverViewId;

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "", "view", "Landroid/view/View;", "config", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.CheckableModifier$1 */
    public static final class AnonymousClass1 extends q implements p {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // di5.p
        public final List<Integer> invoke(View view, MMBaseAccessibilityConfig config) {
            Set<Integer> setKeySet;
            o.g(view, "view");
            o.g(config, "config");
            Map<Integer, l> map = config.getViewRootCheckedMap$plugin_autoaccessibility_release().get(Integer.valueOf(view.getId()));
            if (map == null || (setKeySet = map.keySet()) == null) {
                return null;
            }
            return n0.Q0(setKeySet);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.CheckableModifier$dealNodeInfo$1 */
    public static final class C01211 extends q implements di5.l {
        final /* synthetic */ AccessibilityNodeInfo $nodeInfo;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01211(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super(1);
            this.$view = view;
            this.$nodeInfo = accessibilityNodeInfo;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            di5.l lVar;
            o.g(it, "it");
            Map<Integer, l> map = it.getViewRootCheckedMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
            if (map == null) {
                return Boolean.FALSE;
            }
            View viewFindRoot$plugin_autoaccessibility_release = it.findRoot$plugin_autoaccessibility_release(this.$view, n0.Q0(map.keySet()));
            l lVar2 = map.get(viewFindRoot$plugin_autoaccessibility_release != null ? Integer.valueOf(viewFindRoot$plugin_autoaccessibility_release.getId()) : null);
            if (lVar2 == null) {
                lVar2 = map.get(CheckableModifier.INSTANCE.getLayoutId(this.$view));
            }
            boolean z16 = false;
            if (lVar2 != null && (lVar = (di5.l) lVar2.f319908e) != null && ((Boolean) lVar.invoke(this.$view)).booleanValue()) {
                z16 = true;
            }
            if (!z16) {
                return Boolean.FALSE;
            }
            Object objInvoke = ((di5.l) lVar2.f319907d).invoke(this.$view);
            AccessibilityNodeInfo accessibilityNodeInfo = this.$nodeInfo;
            boolean zBooleanValue = ((Boolean) objInvoke).booleanValue();
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(zBooleanValue);
            CheckableModifier.handler.postDelayed(CheckableModifier.clearTask, 500L);
            return Boolean.TRUE;
        }
    }

    static {
        CheckableModifier checkableModifier = new CheckableModifier();
        INSTANCE = checkableModifier;
        handler = new Handler(Looper.getMainLooper());
        clearTask = new Runnable() { // from class: com.tencent.mm.accessibility.core.provider.CheckableModifier$clearTask$1
            @Override // java.lang.Runnable
            public final void run() {
                CheckableModifier.hoverViewId = -1;
            }
        };
        hoverViewId = -1;
        checkableModifier.addRootIdMapper$plugin_autoaccessibility_release(AnonymousClass1.INSTANCE);
        $stable = 8;
    }

    private CheckableModifier() {
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealAccEvent(View view, AccessibilityEvent event) {
        o.g(view, "view");
        o.g(event, "event");
        if ((event.getEventType() & 128) == 128) {
            hoverViewId = view.hashCode();
        }
        if ((event.getEventType() & 32768) == 32768) {
            hoverViewId = view.hashCode();
            logMsg(TAG, view, "TYPE_VIEW_ACCESSIBILITY_FOCUSED");
        }
        if ((event.getEventType() & 32768) == 32768) {
            hoverViewId = view.hashCode();
        }
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealNodeInfo(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        if (view.hashCode() != hoverViewId) {
            AccUtil accUtil = AccUtil.INSTANCE;
            if (!accUtil.isCoolAssistRunning() && !accUtil.isEnableCallbackRealtime()) {
                return;
            }
        }
        getConfig(view, new C01211(view, nodeInfo));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 5;
    }
}
