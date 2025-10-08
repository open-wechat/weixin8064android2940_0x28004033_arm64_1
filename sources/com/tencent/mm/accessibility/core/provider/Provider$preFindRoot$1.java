package com.tencent.mm.accessibility.core.provider;

import android.view.View;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import di5.l;
import di5.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "config", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Provider$preFindRoot$1 extends q implements l {
    final /* synthetic */ View $view;
    final /* synthetic */ Provider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Provider$preFindRoot$1(Provider provider, View view) {
        super(1);
        this.this$0 = provider;
        this.$view = view;
    }

    @Override // di5.l
    public final Boolean invoke(MMBaseAccessibilityConfig config) {
        o.g(config, "config");
        List list = this.this$0.mappers;
        View view = this.$view;
        ArrayList<List<Integer>> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) ((p) it.next()).invoke(view, config);
            if (list2 != null) {
                arrayList.add(list2);
            }
        }
        View view2 = this.$view;
        while (true) {
            boolean z16 = false;
            for (List<Integer> list3 : arrayList) {
                if (!z16) {
                    if (config.findRoot$plugin_autoaccessibility_release(view2, list3) != null) {
                        z16 = true;
                    }
                }
            }
            return Boolean.valueOf(z16);
        }
    }
}
