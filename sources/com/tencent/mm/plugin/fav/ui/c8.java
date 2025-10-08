package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes3.dex */
public final class c8 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p8 f94982b;

    public c8(p8 p8Var) {
        this.f94982b = p8Var;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        int itemViewType = this.f94982b.getItemViewType(i16);
        return (itemViewType == 18 || itemViewType == 19) ? 3 : 1;
    }
}
