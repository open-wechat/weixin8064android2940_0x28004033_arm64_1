package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o6 implements tw4.t7 {

    /* renamed from: a, reason: collision with root package name */
    public static final o6 f127258a = new o6();

    @Override // tw4.t7
    public final void a(View view) {
        ImageView imageView;
        TextView textView;
        if (view != null && (textView = (TextView) view.findViewById(R.id.f43533oe3)) != null) {
            textView.setTextSize(1, 14.0f);
        }
        if (view == null || (imageView = (ImageView) view.findViewById(R.id.f43532oe2)) == null) {
            return;
        }
        imageView.setImageResource(R.raw.icons_filled_done);
    }
}
