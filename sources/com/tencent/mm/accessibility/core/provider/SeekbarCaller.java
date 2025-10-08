package com.tencent.mm.accessibility.core.provider;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewTag;
import com.tencent.mm.accessibility.core.ViewTagManager;
import di5.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ph5.n0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\"\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0002H\u0016\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/SeekbarCaller;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "", "action", "", "isScrollAction", "Landroid/view/View;", "view", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "Loh5/f0;", "dealNodeInfo", "host", "Landroid/os/Bundle;", "args", "dealOnAction", "getAuthority", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SeekbarCaller extends Provider {
    public static final int $stable = 0;
    public static final SeekbarCaller INSTANCE = new SeekbarCaller();

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.SeekbarCaller$dealOnAction$1 */
    public static final class AnonymousClass1 extends q implements l {
        final /* synthetic */ View $host;
        final /* synthetic */ h0 $pair;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, h0 h0Var) {
            super(1);
            this.$host = view;
            this.$pair = h0Var;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            o.g(it, "it");
            Map<Integer, oh5.l> map = it.getViewRootSeekCallback$plugin_autoaccessibility_release().get(Integer.valueOf(this.$host.getId()));
            if (map == null) {
                return Boolean.FALSE;
            }
            View viewFindRoot$plugin_autoaccessibility_release = it.findRoot$plugin_autoaccessibility_release(this.$host, n0.Q0(map.keySet()));
            h0 h0Var = this.$pair;
            oh5.l lVar = map.get(viewFindRoot$plugin_autoaccessibility_release != null ? Integer.valueOf(viewFindRoot$plugin_autoaccessibility_release.getId()) : null);
            if (lVar == null && (lVar = map.get(SeekbarCaller.INSTANCE.getLayoutId(this.$host))) == null) {
                return Boolean.FALSE;
            }
            h0Var.f292782d = lVar;
            return Boolean.TRUE;
        }
    }

    private SeekbarCaller() {
    }

    private final boolean isScrollAction(int action) {
        return action == 8192 || action == 4096;
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealNodeInfo(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        ViewTag tagData = ViewTagManager.INSTANCE.getTagData(view);
        if (o.b(tagData != null ? tagData.getViewType() : null, SeekBar.class.getName())) {
            nodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            nodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            nodeInfo.setClassName(SeekBar.class.getName());
        }
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealOnAction(View host, int i16, Bundle bundle) {
        oh5.l lVar;
        l lVar2;
        oh5.l lVar3;
        l lVar4;
        o.g(host, "host");
        ViewTag tagData = ViewTagManager.INSTANCE.getTagData(host);
        if (o.b(tagData != null ? tagData.getViewType() : null, SeekBar.class.getName()) && isScrollAction(i16)) {
            h0 h0Var = new h0();
            getConfig(host, new AnonymousClass1(host, h0Var));
            if (i16 == 8192 && (lVar3 = (oh5.l) h0Var.f292782d) != null && (lVar4 = (l) lVar3.f319908e) != null) {
                lVar4.invoke(host);
            }
            if (i16 != 4096 || (lVar = (oh5.l) h0Var.f292782d) == null || (lVar2 = (l) lVar.f319907d) == null) {
                return;
            }
            lVar2.invoke(host);
        }
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 9;
    }
}
