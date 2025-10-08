package com.tencent.mm.plugin.finder.profile.filter;

import android.view.View;

/* loaded from: classes2.dex */
public interface q {
    static /* synthetic */ View j(q qVar, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: genViewFilterView");
        }
        if ((i17 & 1) != 0) {
            i16 = 1;
        }
        return qVar.k(i16);
    }

    View getView();

    void h(boolean z16);

    boolean hasData();

    void i();

    View k(int i16);
}
