package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class qo implements tw4.t7 {

    /* renamed from: a, reason: collision with root package name */
    public static final qo f102995a = new qo();

    @Override // tw4.t7
    public final void a(View view) {
        TextView textView;
        if (view == null || (textView = (TextView) view.findViewById(R.id.f43533oe3)) == null) {
            return;
        }
        textView.setTextSize(1, 14.0f);
    }
}
