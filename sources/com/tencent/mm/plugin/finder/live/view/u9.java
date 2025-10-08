package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f110314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(FinderLiveProductRecordView finderLiveProductRecordView) {
        super(0);
        this.f110314d = finderLiveProductRecordView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f110314d.getRoot().findViewById(R.id.fhf);
    }
}
