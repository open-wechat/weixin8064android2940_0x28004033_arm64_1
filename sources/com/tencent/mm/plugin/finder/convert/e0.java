package com.tencent.mm.plugin.finder.convert;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f97670d;

    /* renamed from: e */
    public final /* synthetic */ int f97671e;

    /* renamed from: f */
    public final /* synthetic */ FinderMediaLayout f97672f;

    public e0(LinkedList linkedList, int i16, FinderMediaLayout finderMediaLayout) {
        this.f97670d = linkedList;
        this.f97671e = i16;
        this.f97672f = finderMediaLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f16 = cl2.z.f(this.f97670d, "FinderColumnCardConvert", false, 2, null);
        int i16 = this.f97671e;
        FinderMediaLayout finderMediaLayout = this.f97672f;
        ViewGroup.LayoutParams layoutParams = finderMediaLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        ViewGroup.LayoutParams layoutParams2 = finderMediaLayout.c().getLayoutParams();
        layoutParams2.width = i16;
        layoutParams2.height = (int) (i16 * f16);
        finderMediaLayout.requestLayout();
    }
}
