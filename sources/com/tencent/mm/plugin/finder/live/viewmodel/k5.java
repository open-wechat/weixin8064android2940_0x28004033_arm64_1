package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class k5 implements tw4.t7 {

    /* renamed from: a, reason: collision with root package name */
    public static final k5 f110738a = new k5();

    @Override // tw4.t7
    public final void a(View view) {
        WeImageView weImageView;
        if (view != null) {
        }
        if (view == null || (weImageView = (WeImageView) view.findViewById(R.id.f43532oe2)) == null) {
            return;
        }
        weImageView.setImageResource(R.raw.icons_filled_done);
    }
}
