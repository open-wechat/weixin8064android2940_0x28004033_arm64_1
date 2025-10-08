package t42;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class y5 {
    public y5(kotlin.jvm.internal.i iVar) {
    }

    public final void a(b52.h observer, c75.s0 holder, View view, y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(observer, "observer");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        String strT = ah0.v.t(itemId);
        view.setOnClickListener(new w5(holder, view, strT, infoEx, observer));
        s65.a1.h(view, new x5(infoEx, observer, strT, holder, itemId));
    }
}
