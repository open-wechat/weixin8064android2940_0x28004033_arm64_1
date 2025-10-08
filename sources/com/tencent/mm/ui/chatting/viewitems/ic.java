package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ic extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f191481b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f191482c;

    public ic a(View view, boolean z16) {
        super.create(view);
        this.f191481b = (TextView) view.findViewById(R.id.inr);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f191482c = (ImageView) view.findViewById(R.id.ins);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }
}
