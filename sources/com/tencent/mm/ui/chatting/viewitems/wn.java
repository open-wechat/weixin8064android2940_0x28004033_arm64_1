package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.NoMeasuredTextView;

/* loaded from: classes7.dex */
public final class wn extends g0 {

    /* renamed from: b */
    public ImageView f192985b;

    /* renamed from: c */
    public NoMeasuredTextView f192986c;

    public wn(xn xnVar) {
    }

    public wn a(View view) {
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicrMsg.ChattingItemHardDeviceMsgLike", "hy: error when inflating", null);
        } else {
            super.create(view);
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.f192985b = (ImageView) view.findViewById(R.id.i1b);
            this.f192986c = (NoMeasuredTextView) view.findViewById(R.id.o_k);
        }
        return this;
    }
}
