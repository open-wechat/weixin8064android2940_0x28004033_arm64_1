package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class i8 {
    public i8(kotlin.jvm.internal.i iVar) {
    }

    public final void a(View view, List ids, int i16) {
        kotlin.jvm.internal.o.g(ids, "ids");
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            View viewFindViewById = view != null ? view.findViewById(((Number) it.next()).intValue()) : null;
            if (viewFindViewById != null) {
                viewFindViewById.animate().alpha(i16 == 0 ? 1.0f : 0.0f).setDuration(150L).withEndAction(new h8(viewFindViewById, i16)).start();
            }
        }
    }
}
