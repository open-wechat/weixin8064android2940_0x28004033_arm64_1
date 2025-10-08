package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ba extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveProductRecordView f109807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba(FinderLiveProductRecordView finderLiveProductRecordView) {
        super(0);
        this.f109807d = finderLiveProductRecordView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveProductRecordView finderLiveProductRecordView = this.f109807d;
        Context context = finderLiveProductRecordView.f109703f;
        if (context == null) {
            kotlin.jvm.internal.o.o("mContext");
            throw null;
        }
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.axi, finderLiveProductRecordView);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) ((ViewGroup) viewInflate).findViewById(R.id.fhi);
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(viewGroup);
        h12.f.n(fVar, viewGroup, true, false, false, 6, null);
        ((TextView) viewGroup.findViewById(R.id.s27)).setTextSize(1, 14.0f);
        ((TextView) viewGroup.findViewById(R.id.fhh)).setTextSize(1, 14.0f);
        ((TextView) viewGroup.findViewById(R.id.t22)).setTextSize(1, 14.0f);
        ((TextView) viewGroup.findViewById(R.id.fhe)).setTextSize(1, 14.0f);
        return viewGroup;
    }
}
