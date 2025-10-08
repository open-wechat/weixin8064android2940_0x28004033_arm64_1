package com.tencent.mm.accessibility.core.provider;

import android.content.res.Resources;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import di5.l;
import di5.p;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ph5.n0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002J'\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0012\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/ContentDescProvider;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Landroid/view/View;", "view", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "Loh5/f0;", "dealNodeInfo", "", "getContentDesc", "", "outRootView", "", "findDescList", "(Landroid/view/View;[Landroid/view/View;)Ljava/lang/Object;", "", "getAuthority", "TAG", "Ljava/lang/String;", "curConfigName", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ContentDescProvider extends Provider {
    public static final int $stable;
    public static final ContentDescProvider INSTANCE;
    public static final String TAG = "MicroMsg.Acc.ContentDescProvider";
    private static String curConfigName;

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "", "view", "Landroid/view/View;", "config", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.ContentDescProvider$1 */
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
            Map<Integer, Object> map = config.getViewRootDescMap$plugin_autoaccessibility_release().get(Integer.valueOf(view.getId()));
            if (map == null || (setKeySet = map.keySet()) == null) {
                return null;
            }
            return n0.Q0(setKeySet);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.ContentDescProvider$findDescList$1 */
    public static final class C01231 extends q implements l {
        final /* synthetic */ View[] $outRootView;
        final /* synthetic */ h0 $res;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01231(View view, View[] viewArr, h0 h0Var) {
            super(1);
            this.$view = view;
            this.$outRootView = viewArr;
            this.$res = h0Var;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            View viewFindRoot$plugin_autoaccessibility_release;
            o.g(it, "it");
            Map<Integer, Object> map = it.getViewRootDescMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
            if (map != null && (viewFindRoot$plugin_autoaccessibility_release = it.findRoot$plugin_autoaccessibility_release(this.$view, n0.Q0(map.keySet()))) != null) {
                this.$outRootView[0] = viewFindRoot$plugin_autoaccessibility_release;
                h0 h0Var = this.$res;
                Object obj = map.get(Integer.valueOf(viewFindRoot$plugin_autoaccessibility_release.getId()));
                if (obj == null) {
                    obj = map.get(ContentDescProvider.INSTANCE.getLayoutId(viewFindRoot$plugin_autoaccessibility_release));
                }
                h0Var.f292782d = obj;
                ContentDescProvider contentDescProvider = ContentDescProvider.INSTANCE;
                ContentDescProvider.curConfigName = it.getClass().getName();
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.ContentDescProvider$getContentDesc$1 */
    public static final class C01241 extends q implements l {
        final /* synthetic */ Object $content;
        final /* synthetic */ f0 $contentIndex;
        final /* synthetic */ String[] $params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01241(String[] strArr, f0 f0Var, Object obj) {
            super(1);
            this.$params = strArr;
            this.$contentIndex = f0Var;
            this.$content = obj;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            o.g(it, "it");
            String[] strArr = this.$params;
            int i16 = this.$contentIndex.f292775d / 2;
            String str = it.getParamMap$plugin_autoaccessibility_release().get(this.$content);
            if (str == null) {
                return Boolean.FALSE;
            }
            strArr[i16] = str;
            return Boolean.TRUE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.ContentDescProvider$getContentDesc$3 */
    public static final class AnonymousClass3 extends q implements l {
        final /* synthetic */ Object $content;
        final /* synthetic */ h0 $contentDesc;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(h0 h0Var, Object obj) {
            super(1);
            this.$contentDesc = h0Var;
            this.$content = obj;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            o.g(it, "it");
            h0 h0Var = this.$contentDesc;
            String str = it.getParamMap$plugin_autoaccessibility_release().get(this.$content);
            if (str == null) {
                return Boolean.FALSE;
            }
            h0Var.f292782d = str;
            return Boolean.TRUE;
        }
    }

    static {
        ContentDescProvider contentDescProvider = new ContentDescProvider();
        INSTANCE = contentDescProvider;
        curConfigName = "";
        contentDescProvider.addRootIdMapper$plugin_autoaccessibility_release(AnonymousClass1.INSTANCE);
        $stable = 8;
    }

    private ContentDescProvider() {
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealNodeInfo(View view, AccessibilityNodeInfo nodeInfo) throws Resources.NotFoundException {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        String contentDesc = getContentDesc(view);
        if (contentDesc != null) {
            nodeInfo.setContentDescription(contentDesc);
        }
    }

    public final Object findDescList(View view, View[] outRootView) {
        o.g(view, "view");
        o.g(outRootView, "outRootView");
        h0 h0Var = new h0();
        getConfig(view, new C01231(view, outRootView, h0Var));
        return h0Var.f292782d;
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x023d A[PHI: r0
  0x023d: PHI (r0v26 java.lang.String) = (r0v25 java.lang.String), (r0v27 java.lang.String) binds: [B:321:0x024e, B:314:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getContentDesc(android.view.View r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 707
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.accessibility.core.provider.ContentDescProvider.getContentDesc(android.view.View):java.lang.String");
    }
}
