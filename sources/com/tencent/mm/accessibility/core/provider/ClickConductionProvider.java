package com.tencent.mm.accessibility.core.provider;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.uitl.AccUtil;
import di5.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ph5.n0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\f\u0010\r\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/ClickConductionProvider;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Landroid/view/View;", "view", "Loh5/f0;", "dealOnViewInflateAsync", "Landroid/view/accessibility/AccessibilityEvent;", "event", "dealAccEvent", "", "getAuthority", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ClickConductionProvider extends Provider {
    public static final int $stable = 0;
    public static final ClickConductionProvider INSTANCE = new ClickConductionProvider();
    public static final String TAG = "MicroMsg.Acc.ClickConductionProvider";

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.ClickConductionProvider$dealAccEvent$1 */
    public static final class AnonymousClass1 extends q implements l {
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view) {
            super(1);
            this.$view = view;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            View viewFindRoot$plugin_autoaccessibility_release;
            o.g(it, "it");
            Map<Integer, oh5.l> map = it.getClickViewRootTargetMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
            if (map != null && (viewFindRoot$plugin_autoaccessibility_release = it.findRoot$plugin_autoaccessibility_release(this.$view, n0.Q0(map.keySet()))) != null) {
                oh5.l lVar = map.get(Integer.valueOf(viewFindRoot$plugin_autoaccessibility_release.getId()));
                if (lVar == null && (lVar = map.get(ClickConductionProvider.INSTANCE.getLayoutId(viewFindRoot$plugin_autoaccessibility_release))) == null) {
                    return Boolean.FALSE;
                }
                ClickConductionProvider.INSTANCE.logMsg(ClickConductionProvider.TAG, this.$view, "success Found data, perform Click");
                if (((Boolean) ((l) lVar.f319908e).invoke(this.$view)).booleanValue()) {
                    View viewFindViewById = viewFindRoot$plugin_autoaccessibility_release.findViewById(((Number) lVar.f319907d).intValue());
                    if (viewFindViewById == null) {
                        return Boolean.FALSE;
                    }
                    viewFindViewById.performClick();
                }
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.ClickConductionProvider$dealOnViewInflateAsync$1 */
    public static final class C01221 extends q implements l {
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01221(View view) {
            super(1);
            this.$view = view;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            o.g(it, "it");
            if (!it.getClickViewRootTargetMap$plugin_autoaccessibility_release().containsKey(Integer.valueOf(this.$view.getId()))) {
                return Boolean.FALSE;
            }
            ClickConductionProvider.INSTANCE.logMsg(ClickConductionProvider.TAG, this.$view, "set Clickable true");
            this.$view.setClickable(true);
            return Boolean.TRUE;
        }
    }

    private ClickConductionProvider() {
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealAccEvent(View view, AccessibilityEvent event) {
        o.g(view, "view");
        o.g(event, "event");
        if ((event.getEventType() & 1) == 1 && AccUtil.INSTANCE.isAccessibilityEnabled()) {
            logMsg(TAG, view, "ClickEvent get");
            getConfig(view, new AnonymousClass1(view));
        }
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealOnViewInflateAsync(View view) {
        o.g(view, "view");
        getConfig(view, new C01221(view));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 6;
    }
}
