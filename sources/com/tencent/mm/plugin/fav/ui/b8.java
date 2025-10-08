package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b8 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f94961d;

    public b8(p8 p8Var) {
        this.f94961d = p8Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        int iF = is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36550dv);
        switch (this.f94961d.getItemViewType(iT0)) {
            case 18:
            case 19:
                if (iT0 != 0) {
                    outRect.top = iF;
                } else {
                    outRect.top = iF / 2;
                }
                outRect.bottom = iF;
                outRect.right = iF;
                outRect.left = iF;
                break;
            case 20:
                if (iT0 % 3 == 0) {
                    outRect.right = iF;
                }
                outRect.left = iF;
                outRect.bottom = iF;
                break;
            case 21:
                if (((iT0 - r5.f95653d.size()) - 1) % 3 == 0) {
                    outRect.right = iF;
                }
                outRect.left = iF;
                outRect.bottom = iF;
                break;
        }
    }
}
