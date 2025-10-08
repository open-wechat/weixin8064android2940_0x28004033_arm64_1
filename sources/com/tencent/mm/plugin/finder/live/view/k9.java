package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f110074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(FinderLiveProductRecordView finderLiveProductRecordView) {
        super(0);
        this.f110074d = finderLiveProductRecordView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f110074d.getRoot().findViewById(R.id.t1y);
    }
}
