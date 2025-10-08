package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.l5;

/* loaded from: classes8.dex */
public final class m {
    public m(kotlin.jvm.internal.i iVar) {
    }

    public final yc1.e a(k6 runtime) {
        View rootView;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        l5 l5VarD0 = runtime.d0();
        View viewFindViewById = (l5VarD0 == null || (rootView = l5VarD0.getRootView()) == null) ? null : rootView.findViewById(R.id.w_);
        if (viewFindViewById instanceof yc1.e) {
            return (yc1.e) viewFindViewById;
        }
        return null;
    }
}
