package com.tencent.mm.ui.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class p6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f197332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f197333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f197334g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f197335h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f197336i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f197337m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f197338n;

    public p6(View view, View view2, Context context, int i16, View view3, float f16, ViewGroup viewGroup, boolean z16) {
        this.f197331d = view;
        this.f197332e = view2;
        this.f197333f = context;
        this.f197334g = i16;
        this.f197335h = view3;
        this.f197336i = f16;
        this.f197337m = viewGroup;
        this.f197338n = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        View view2;
        View view3 = this.f197331d;
        if (view3 == null || (view = this.f197332e) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i16 = marginLayoutParams.topMargin;
        int i17 = this.f197334g;
        Context context = this.f197333f;
        int iB = is4.a.b(context, i17);
        if (view3.getMeasuredHeight() <= 0 || (view2 = this.f197335h) == null) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i16 == iB) {
                return;
            } else {
                marginLayoutParams.topMargin = iB;
            }
        } else {
            int iC = (int) ((oj.h(context).y - nk.c(context)) - this.f197336i);
            int[] iArr = new int[2];
            if (view2.getTag(view2.getId()) == null) {
                view2.getLocationOnScreen(iArr);
                view2.setTag(view2.getId(), iArr);
            } else {
                iArr = (int[]) view2.getTag(view2.getId());
            }
            ViewGroup viewGroup = this.f197337m;
            if (viewGroup != null && iC >= iArr[1] + view2.getMeasuredHeight() + iB + view.getMeasuredHeight()) {
                int iJ = ((iC - nk.j(context)) - (this.f197338n ? 0 : qo4.l1.a(context))) - view.getMeasuredHeight();
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (i16 == iJ) {
                    return;
                }
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
                if (com.tencent.mm.sdk.platformtools.x8.C0(view.getTag(), "no_first")) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    viewGroup2.addView(view);
                } else {
                    viewGroup.removeView(viewGroup2);
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    RelativeLayout relativeLayout = new RelativeLayout(context);
                    relativeLayout.addView(viewGroup2);
                    relativeLayout.setLayoutParams(layoutParams);
                    viewGroup.addView(relativeLayout);
                    ((ViewGroup) view.getParent()).removeView(view);
                    relativeLayout.addView(view);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams2.topMargin = iJ;
                marginLayoutParams2.bottomMargin = 0;
                view.setLayoutParams(marginLayoutParams2);
                View view4 = this.f197332e;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/ui/tools/ScrollViewHelper$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/tools/ScrollViewHelper$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setTag("no_first");
                viewGroup.requestLayout();
                return;
            }
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i16 == iB) {
                return;
            }
            ((ViewGroup) view.getParent()).removeView(view);
            ((ViewGroup) view2.getParent()).addView(view);
            marginLayoutParams.topMargin = iB;
        }
        View view5 = this.f197332e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/ui/tools/ScrollViewHelper$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/ui/tools/ScrollViewHelper$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setLayoutParams(marginLayoutParams);
        view.requestLayout();
    }
}
