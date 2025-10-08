package com.tencent.mm.plugin.finder.ui.at;

import androidx.lifecycle.k0;
import com.tencent.mm.ui.base.AlphabetScrollBar;

/* loaded from: classes.dex */
public final class e implements k0 {

    /* renamed from: d */
    public final /* synthetic */ k f121213d;

    public e(k kVar) {
        this.f121213d = kVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        k kVar;
        AlphabetScrollBar alphabetScrollBar;
        if (((qb3.o) obj).f335231a != qb3.p.f335235f || (alphabetScrollBar = (kVar = this.f121213d).f121223v) == null) {
            return;
        }
        alphabetScrollBar.setAlphabet((String[]) kVar.N().C.toArray(new String[0]));
    }
}
