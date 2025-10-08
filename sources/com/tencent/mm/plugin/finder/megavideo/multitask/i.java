package com.tencent.mm.plugin.finder.megavideo.multitask;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.view.u;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.CustomViewPager;

/* loaded from: classes6.dex */
public final class i extends s83.i {

    /* renamed from: q, reason: collision with root package name */
    public final View f113942q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f113943r;

    public i(Activity activity, CustomViewPager customViewPager, View view) {
        super(activity, customViewPager);
        this.f113942q = view;
        this.f113943r = new Rect();
    }

    @Override // s83.i, s83.c
    public boolean g() {
        return true;
    }

    @Override // s83.i, s83.c
    public View getContentView() {
        return this.f353835d instanceof MMActivity ? super.getContentView() : this.f113942q;
    }

    @Override // s83.i, s83.c
    public View getMaskView() {
        return this.f353835d instanceof MMActivity ? super.getMaskView() : getContentView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s83.i
    public boolean n(int i16, ViewGroup parent, float f16, float f17) {
        kotlin.jvm.internal.o.g(parent, "parent");
        int childCount = parent.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = parent.getChildAt(i17);
            if ((childAt instanceof u) && ((u) childAt).canScrollHorizontally(i16, parent, f16, f17)) {
                Rect rect = this.f113943r;
                childAt.getGlobalVisibleRect(rect);
                if (rect.contains((int) f16, (int) f17)) {
                    return true;
                }
            } else if ((childAt instanceof ViewGroup) && n(i16, (ViewGroup) childAt, f16, f17)) {
                return true;
            }
        }
        return false;
    }
}
