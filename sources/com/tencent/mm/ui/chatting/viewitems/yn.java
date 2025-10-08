package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class yn extends g0 {

    /* renamed from: b */
    public ImageView f193149b;

    /* renamed from: c */
    public TextView f193150c;

    public yn(zn znVar) {
    }

    public yn a(View view) {
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemHardDeviceMsgPush", "hy: error when inflating", null);
        } else {
            super.create(view);
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.f193149b = (ImageView) view.findViewById(R.id.ld4);
            this.f193150c = (TextView) view.findViewById(R.id.o_k);
        }
        return this;
    }
}
