package com.tencent.mm.plugin.finder.assist;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class d7 implements tw4.t7 {

    /* renamed from: a, reason: collision with root package name */
    public static final d7 f96616a = new d7();

    @Override // tw4.t7
    public final void a(View view) {
        TextView textView;
        if (view == null || (textView = (TextView) view.findViewById(R.id.f43533oe3)) == null) {
            return;
        }
        textView.setTextSize(1, 14.0f);
    }
}
