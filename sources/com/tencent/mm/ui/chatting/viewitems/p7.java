package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class p7 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public final MMNeat7extView f192046b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f192047c;

    public p7(View view, Boolean bool) {
        super.create(view);
        this.f192046b = (MMNeat7extView) view.findViewById(R.id.f5h);
        ImageView imageView = (ImageView) view.findViewById(R.id.f5g);
        this.f192047c = (ImageView) view.findViewById(R.id.f5e);
        imageView.setImageDrawable(com.tencent.mm.ui.gk.e(imageView.getContext(), R.raw.icons_outlined_finder_icon, is4.a.d(imageView.getContext(), R.color.f35367a7)));
        bool.booleanValue();
    }
}
