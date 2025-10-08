package vt4;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.t0;

/* loaded from: classes10.dex */
public final class c extends t0 {

    /* renamed from: b */
    public final /* synthetic */ g f386142b;

    /* renamed from: c */
    public final /* synthetic */ GridLayoutManager f386143c;

    public c(g gVar, GridLayoutManager gridLayoutManager) {
        this.f386142b = gVar;
        this.f386143c = gridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        switch (this.f386142b.f386151f.getItemViewType(i16)) {
            case 100:
            case 101:
            case 104:
            case 105:
            case 106:
            case 108:
                return this.f386143c.f7537w;
            case 102:
            case 103:
            case 107:
            default:
                return 1;
        }
    }
}
