package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class wk extends androidx.recyclerview.widget.l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f105147n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk(int i16, MMActivity mMActivity) {
        super(mMActivity);
        this.f105147n = i16;
    }

    @Override // androidx.recyclerview.widget.l1
    public int k(int i16) {
        int i17 = this.f105147n;
        return i17 > 0 ? i17 : super.k(i16);
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        int i17 = this.f105147n;
        return i17 > 0 ? i17 : super.l(i16);
    }

    @Override // androidx.recyclerview.widget.l1
    public int n() {
        return -1;
    }
}
