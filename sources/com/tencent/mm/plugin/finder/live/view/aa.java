package com.tencent.mm.plugin.finder.live.view;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class aa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f109785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(FinderLiveProductRecordView finderLiveProductRecordView) {
        super(0);
        this.f109785d = finderLiveProductRecordView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveProductRecordView finderLiveProductRecordView = this.f109785d;
        ViewGroup viewGroup = (ViewGroup) finderLiveProductRecordView.getRoot().findViewById(R.id.fhg);
        viewGroup.setOnClickListener(new z9(finderLiveProductRecordView));
        return viewGroup;
    }
}
