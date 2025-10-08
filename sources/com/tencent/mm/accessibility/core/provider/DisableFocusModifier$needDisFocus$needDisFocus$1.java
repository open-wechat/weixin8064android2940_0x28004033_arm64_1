package com.tencent.mm.accessibility.core.provider;

import android.view.View;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import di5.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "config", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DisableFocusModifier$needDisFocus$needDisFocus$1 extends q implements l {
    final /* synthetic */ View $view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisableFocusModifier$needDisFocus$needDisFocus$1(View view) {
        super(1);
        this.$view = view;
    }

    @Override // di5.l
    public final Boolean invoke(MMBaseAccessibilityConfig config) {
        o.g(config, "config");
        List<Integer> list = config.getDisFocusViewRootMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
        if (list == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(config.findRoot$plugin_autoaccessibility_release(this.$view, list) != null);
    }
}
