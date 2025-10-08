package com.tencent.mm.accessibility.core.provider;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewTag;
import com.tencent.mm.accessibility.core.ViewTagManager;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.accessibility.uitl.IdUtil;
import di5.l;
import di5.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J$\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/DisableChildModifier;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Landroid/view/View;", "root", "Lkotlin/Function1;", "Loh5/f0;", "visitor", "visitChild", "view", "callback", "needDisFocusChild", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "dealNodeInfo", "dealOnViewInflateAsync", "", "getAuthority", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class DisableChildModifier extends Provider {
    public static final int $stable = 0;
    public static final DisableChildModifier INSTANCE;
    public static final String TAG = "MicroMsg.Acc.DisableChildModifier";

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "", "view", "Landroid/view/View;", "config", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.DisableChildModifier$1 */
    public static final class AnonymousClass1 extends q implements p {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // di5.p
        public final List<Integer> invoke(View view, MMBaseAccessibilityConfig config) {
            o.g(view, "view");
            o.g(config, "config");
            return config.getDisableChildViewRootMap$plugin_autoaccessibility_release().get(Integer.valueOf(view.getId()));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Loh5/f0;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.core.provider.DisableChildModifier$dealOnViewInflateAsync$1 */
    public static final class C01251 extends q implements l {
        final /* synthetic */ View $view;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Loh5/f0;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.accessibility.core.provider.DisableChildModifier$dealOnViewInflateAsync$1$1 */
        public static final class C00501 extends q implements l {
            final /* synthetic */ View $view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00501(View view) {
                super(1);
                this.$view = view;
            }

            @Override // di5.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return f0.f319900a;
            }

            public final void invoke(View it) {
                o.g(it, "it");
                ViewTag tagData = ViewTagManager.INSTANCE.getTagData(it);
                if (tagData != null) {
                    tagData.setDisableFocusFlag(Boolean.TRUE);
                }
                DisableChildModifier.INSTANCE.logMsg(DisableChildModifier.TAG, this.$view, "success set tag_acc_disable_flag on child" + IdUtil.INSTANCE.getName(this.$view.getId()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01251(View view) {
            super(1);
            this.$view = view;
        }

        @Override // di5.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((View) obj);
            return f0.f319900a;
        }

        public final void invoke(View it) {
            o.g(it, "it");
            DisableChildModifier disableChildModifier = DisableChildModifier.INSTANCE;
            View view = this.$view;
            disableChildModifier.visitChild(view, new C00501(view));
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.DisableChildModifier$needDisFocusChild$1 */
    public static final class C01261 extends q implements l {
        final /* synthetic */ l $callback;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01261(View view, l lVar) {
            super(1);
            this.$view = view;
            this.$callback = lVar;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            o.g(it, "it");
            List<Integer> list = it.getDisableChildViewRootMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
            if (list == null) {
                return Boolean.FALSE;
            }
            DisableChildModifier.INSTANCE.logMsg(DisableChildModifier.TAG, this.$view, "find rootIds, prepare findRoot");
            if (it.findRoot$plugin_autoaccessibility_release(this.$view, list) != null) {
                this.$callback.invoke(this.$view);
            }
            return Boolean.TRUE;
        }
    }

    static {
        DisableChildModifier disableChildModifier = new DisableChildModifier();
        INSTANCE = disableChildModifier;
        disableChildModifier.addRootIdMapper$plugin_autoaccessibility_release(AnonymousClass1.INSTANCE);
    }

    private DisableChildModifier() {
    }

    private final void needDisFocusChild(View view, l lVar) {
        getConfig(view, new C01261(view, lVar));
    }

    public final void visitChild(View view, l lVar) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                o.d(childAt);
                lVar.invoke(childAt);
                visitChild(childAt, lVar);
            }
        }
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealNodeInfo(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        ViewTag tagData = ViewTagManager.INSTANCE.getTagData(view);
        if (tagData != null ? o.b(tagData.getDisableFocusFlag(), Boolean.TRUE) : false) {
            nodeInfo.setVisibleToUser(false);
            view.setImportantForAccessibility(4);
        }
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealOnViewInflateAsync(View view) {
        o.g(view, "view");
        needDisFocusChild(view, new C01251(view));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return (AccUtil.INSTANCE.isAccessibilityEnabled() ? 1 : 0) | 2;
    }
}
