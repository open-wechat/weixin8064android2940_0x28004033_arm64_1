package com.tencent.mm.accessibility.core.provider;

import android.view.View;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.uitl.IdUtil;
import di5.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\t\u0010\n\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/OrderProvider;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Landroid/view/View;", "view", "Loh5/f0;", "dealOnViewInflateAsync", "", "getAuthority", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class OrderProvider extends Provider {
    public static final int $stable = 0;
    public static final OrderProvider INSTANCE = new OrderProvider();
    public static final String TAG = "MicroMsg.Acc.OrderProvider";

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.OrderProvider$dealOnViewInflateAsync$1 */
    public static final class AnonymousClass1 extends q implements l {
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view) {
            super(1);
            this.$view = view;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            boolean z16;
            int[] iArr;
            o.g(it, "it");
            int[] iArr2 = it.getGlobalTraversalMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
            boolean z17 = true;
            if (iArr2 != null) {
                View view = this.$view;
                view.setAccessibilityTraversalBefore(iArr2[0]);
                view.setAccessibilityTraversalAfter(iArr2[1]);
                OrderProvider orderProvider = OrderProvider.INSTANCE;
                StringBuilder sb6 = new StringBuilder("success set globalTraversal, before:");
                IdUtil idUtil = IdUtil.INSTANCE;
                sb6.append(idUtil.getName(iArr2[0]));
                sb6.append(" after:");
                sb6.append(idUtil.getName(iArr2[1]));
                orderProvider.logMsg(OrderProvider.TAG, view, sb6.toString());
                z16 = true;
            } else {
                z16 = false;
            }
            Map<Integer, Map<Integer, int[]>> localTraversalMap$plugin_autoaccessibility_release = it.getLocalTraversalMap$plugin_autoaccessibility_release();
            OrderProvider orderProvider2 = OrderProvider.INSTANCE;
            Map<Integer, int[]> map = localTraversalMap$plugin_autoaccessibility_release.get(orderProvider2.getLayoutId(this.$view));
            if (map == null || (iArr = map.get(Integer.valueOf(this.$view.getId()))) == null) {
                z17 = z16;
            } else {
                View view2 = this.$view;
                view2.setAccessibilityTraversalBefore(iArr[0]);
                view2.setAccessibilityTraversalAfter(iArr[1]);
                StringBuilder sb7 = new StringBuilder("success set localTraversal, before:");
                IdUtil idUtil2 = IdUtil.INSTANCE;
                sb7.append(idUtil2.getName(iArr[0]));
                sb7.append(" after:");
                sb7.append(idUtil2.getName(iArr[1]));
                orderProvider2.logMsg(OrderProvider.TAG, view2, sb7.toString());
            }
            return Boolean.valueOf(z17);
        }
    }

    private OrderProvider() {
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealOnViewInflateAsync(View view) {
        o.g(view, "view");
        getConfig(view, new AnonymousClass1(view));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 2;
    }
}
