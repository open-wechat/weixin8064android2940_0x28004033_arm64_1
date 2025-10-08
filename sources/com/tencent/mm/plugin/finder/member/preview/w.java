package com.tencent.mm.plugin.finder.member.preview;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;

/* loaded from: classes2.dex */
public final class w implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f114371a;

    public w(b0 b0Var) {
        this.f114371a = b0Var;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        float f16;
        b0 b0Var = this.f114371a;
        ViewGroup viewGroup = b0Var.f114251e;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("previewContainer");
            throw null;
        }
        float scrollY = viewGroup.getScrollY();
        AppCompatActivity activity = b0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        b bVar = (b) d05.z.f207384a.a(activity).a(b.class);
        bVar.getClass();
        float fMin = Math.min(1.0f, (Math.abs(scrollY) * 1.0f) / bVar.f228683q);
        if (fMin < 0.5f) {
            f16 = (0.5f - fMin) / 0.5f;
            View view = bVar.f228676g;
            if (view != null) {
                view.setBackgroundColor(bVar.f228681o);
            }
            FrameLayout frameLayout = bVar.f228679m;
            if (frameLayout != null) {
                frameLayout.setAlpha(0.0f);
            }
            bVar.J3(fMin, f16);
        } else {
            f16 = (fMin - 0.5f) / 0.5f;
            int i16 = (int) (255 * f16);
            View view2 = bVar.f228676g;
            if (view2 != null) {
                view2.setBackgroundColor(gk.a(bVar.f228682p, i16));
            }
            FrameLayout frameLayout2 = bVar.f228679m;
            if (frameLayout2 != null) {
                frameLayout2.setAlpha(f16);
            }
            bVar.J3(fMin, f16);
        }
        m2.j(d05.o.TAG, "alpha : " + f16, null);
    }
}
