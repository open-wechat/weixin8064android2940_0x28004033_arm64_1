package jq4;

import androidx.recyclerview.widget.t0;

/* loaded from: classes10.dex */
public final class c extends t0 {

    /* renamed from: b */
    public final /* synthetic */ h f282303b;

    public c(h hVar) {
        this.f282303b = hVar;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        iq4.q qVar = this.f282303b.f282318p;
        if (qVar != null) {
            if (qVar.getItemViewType(i16) == 2) {
                return 3;
            }
        }
        return 1;
    }
}
