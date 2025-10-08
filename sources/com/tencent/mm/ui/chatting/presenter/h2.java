package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class h2 extends com.tencent.mm.ui.chatting.adapter.h0 {

    /* renamed from: e */
    public final LinearLayout f189925e;

    /* renamed from: f */
    public final /* synthetic */ k2 f189926f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(k2 k2Var, View view) {
        super(view);
        this.f189926f = k2Var;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pv3);
        this.f189925e = linearLayout;
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new g2(this, k2Var, view));
    }
}
