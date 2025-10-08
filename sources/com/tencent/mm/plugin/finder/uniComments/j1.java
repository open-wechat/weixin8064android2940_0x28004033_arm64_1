package com.tencent.mm.plugin.finder.uniComments;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.t7;

/* loaded from: classes3.dex */
public final class j1 implements t7 {

    /* renamed from: a, reason: collision with root package name */
    public static final j1 f122496a = new j1();

    @Override // tw4.t7
    public final void a(View view) {
        TextView textView;
        if (view == null || (textView = (TextView) view.findViewById(R.id.f43533oe3)) == null) {
            return;
        }
        textView.setTextSize(1, 14.0f);
    }
}
