package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingAskShareMvvmView;

/* loaded from: classes7.dex */
public final class k3 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ChattingAskShareMvvmView f191620b;

    public final k3 a(View view, boolean z16) {
        if (view == null) {
            return this;
        }
        super.create(view);
        View viewFindViewById = view.findViewById(R.id.sja);
        this.f191620b = viewFindViewById instanceof ChattingAskShareMvvmView ? (ChattingAskShareMvvmView) viewFindViewById : null;
        View viewFindViewById2 = view.findViewById(R.id.bqx);
        this.stateIV = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        View viewFindViewById3 = view.findViewById(R.id.bkf);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.CheckBox");
        this.checkBox = (CheckBox) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.bpa);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.view.View");
        this.maskView = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.brc);
        this.userTV = viewFindViewById5 instanceof TextView ? (TextView) viewFindViewById5 : null;
        return this;
    }
}
