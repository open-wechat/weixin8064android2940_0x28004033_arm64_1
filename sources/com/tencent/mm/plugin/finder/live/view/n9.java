package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f110167d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(FinderLiveProductRecordView finderLiveProductRecordView) {
        super(0);
        this.f110167d = finderLiveProductRecordView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveProductRecordView finderLiveProductRecordView = this.f110167d;
        View viewFindViewById = finderLiveProductRecordView.getRoot().findViewById(R.id.f41311t21);
        viewFindViewById.setOnClickListener(new m9(finderLiveProductRecordView));
        return viewFindViewById;
    }
}
