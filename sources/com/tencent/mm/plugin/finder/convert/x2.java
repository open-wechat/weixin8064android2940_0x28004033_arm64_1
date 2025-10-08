package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f99214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f99215e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99216f;

    public x2(View view, View view2, c75.s0 s0Var) {
        this.f99214d = view;
        this.f99215e = view2;
        this.f99216f = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView;
        View view = this.f99214d;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = this.f99215e.getMeasuredWidth();
            view.setLayoutParams(layoutParams);
            int dimensionPixelOffset = layoutParams.width - this.f99216f.f20431e.getResources().getDimensionPixelOffset(R.dimen.f36527d8);
            if (dimensionPixelOffset <= 0 || (textView = (TextView) view.findViewById(R.id.f40488c75)) == null) {
                return;
            }
            textView.setMaxWidth(dimensionPixelOffset);
        }
    }
}
