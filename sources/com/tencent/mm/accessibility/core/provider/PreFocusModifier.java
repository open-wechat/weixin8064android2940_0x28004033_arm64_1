package com.tencent.mm.accessibility.core.provider;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import di5.l;
import di5.p;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ph5.n0;
import rd5.t0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\f\u0010\r\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/PreFocusModifier;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Landroid/view/View;", "view", "Loh5/f0;", "dealOnViewInflateAsync", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "dealNodeInfo", "", "getAuthority", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class PreFocusModifier extends Provider {
    public static final int $stable = 0;
    public static final PreFocusModifier INSTANCE;
    public static final String TAG = "MicroMsg.Acc.PreFocusModifier";

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "", "view", "Landroid/view/View;", "config", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.PreFocusModifier$1 */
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
            Map<Integer, l> map = config.getViewRootCallbackMap$plugin_autoaccessibility_release().get(Integer.valueOf(view.getId()));
            if (map == null || (setKeySet = map.keySet()) == null) {
                return null;
            }
            return n0.Q0(setKeySet);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.PreFocusModifier$dealNodeInfo$1 */
    public static final class C01271 extends q implements l {
        final /* synthetic */ AccessibilityNodeInfo $nodeInfo;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01271(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super(1);
            this.$view = view;
            this.$nodeInfo = accessibilityNodeInfo;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            o.g(it, "it");
            if (!it.getViewRootCallbackMap$plugin_autoaccessibility_release().containsKey(Integer.valueOf(this.$view.getId())) && !it.getViewRootDescMap$plugin_autoaccessibility_release().containsKey(Integer.valueOf(this.$view.getId())) && !it.getTalkMap$plugin_autoaccessibility_release().containsKey(Integer.valueOf(this.$view.getId())) && !it.getClickViewRootTargetMap$plugin_autoaccessibility_release().containsKey(Integer.valueOf(this.$view.getId()))) {
                Integer startViewId = it.getStartViewId();
                int id6 = this.$view.getId();
                if (startViewId == null || startViewId.intValue() != id6) {
                    return Boolean.FALSE;
                }
            }
            this.$nodeInfo.setFocusable(true);
            return Boolean.TRUE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.PreFocusModifier$dealOnViewInflateAsync$1 */
    public static final class C01281 extends q implements l {
        final /* synthetic */ View $view;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.accessibility.core.provider.PreFocusModifier$dealOnViewInflateAsync$1$1 */
        public static final class RunnableC00511 implements Runnable {
            final /* synthetic */ View $view;

            public RunnableC00511(View view) {
                view = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                view.setImportantForAccessibility(1);
                PreFocusModifier.INSTANCE.logMsg(PreFocusModifier.TAG, view, "success pre focus");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01281(View view) {
            super(1);
            this.$view = view;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            o.g(it, "it");
            if (!it.getViewRootCallbackMap$plugin_autoaccessibility_release().containsKey(Integer.valueOf(this.$view.getId())) && !it.getViewRootDescMap$plugin_autoaccessibility_release().containsKey(Integer.valueOf(this.$view.getId())) && !it.getTalkMap$plugin_autoaccessibility_release().containsKey(Integer.valueOf(this.$view.getId()))) {
                Integer startViewId = it.getStartViewId();
                int id6 = this.$view.getId();
                if (startViewId == null || startViewId.intValue() != id6) {
                    return Boolean.FALSE;
                }
            }
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.accessibility.core.provider.PreFocusModifier.dealOnViewInflateAsync.1.1
                final /* synthetic */ View $view;

                public RunnableC00511(View view) {
                    view = view;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    view.setImportantForAccessibility(1);
                    PreFocusModifier.INSTANCE.logMsg(PreFocusModifier.TAG, view, "success pre focus");
                }
            });
            return Boolean.TRUE;
        }
    }

    static {
        PreFocusModifier preFocusModifier = new PreFocusModifier();
        INSTANCE = preFocusModifier;
        preFocusModifier.addRootIdMapper$plugin_autoaccessibility_release(AnonymousClass1.INSTANCE);
    }

    private PreFocusModifier() {
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealNodeInfo(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        super.dealNodeInfo(view, nodeInfo);
        getConfig(view, new C01271(view, nodeInfo));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealOnViewInflateAsync(View view) {
        o.g(view, "view");
        getConfig(view, new C01281(view));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 3;
    }
}
