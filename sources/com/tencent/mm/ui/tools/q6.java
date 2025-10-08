package com.tencent.mm.ui.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f197370e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f197371f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f197372g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f197373h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f197374i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ NestedScrollView f197375m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f197376n;

    public q6(View view, View view2, Context context, int i16, View view3, float f16, NestedScrollView nestedScrollView, boolean z16) {
        this.f197369d = view;
        this.f197370e = view2;
        this.f197371f = context;
        this.f197372g = i16;
        this.f197373h = view3;
        this.f197374i = f16;
        this.f197375m = nestedScrollView;
        this.f197376n = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        View view2;
        View view3 = this.f197369d;
        if (view3 == null || (view = this.f197370e) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams layoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i16 = layoutParams.topMargin;
        int i17 = this.f197372g;
        Context context = this.f197371f;
        int iB = is4.a.b(context, i17);
        if (view3.getMeasuredHeight() <= 0 || (view2 = this.f197373h) == null) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i16 == iB) {
                return;
            } else {
                layoutParams.topMargin = iB;
            }
        } else {
            int height = (int) (((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight() - this.f197374i);
            int[] iArr = new int[2];
            if (view2.getTag(view2.getId()) == null) {
                view2.getLocationOnScreen(iArr);
                view2.setTag(view2.getId(), iArr);
            } else {
                iArr = (int[]) view2.getTag(view2.getId());
            }
            NestedScrollView nestedScrollView = this.f197375m;
            if (nestedScrollView != null && height >= iArr[1] + view2.getMeasuredHeight() + iB + view.getMeasuredHeight()) {
                int iJ = ((height - nk.j(context)) - (this.f197376n ? 0 : qo4.l1.a(context))) - view.getMeasuredHeight();
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (i16 == iJ) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) nestedScrollView.getChildAt(0);
                if (com.tencent.mm.sdk.platformtools.x8.C0(view.getTag(), "no_first")) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    viewGroup.addView(view);
                } else {
                    nestedScrollView.removeView(viewGroup);
                    ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
                    RelativeLayout relativeLayout = new RelativeLayout(context);
                    relativeLayout.addView(viewGroup);
                    relativeLayout.setLayoutParams(layoutParams2);
                    nestedScrollView.addView(relativeLayout);
                    ((ViewGroup) view.getParent()).removeView(view);
                    relativeLayout.addView(view);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.topMargin = iJ;
                marginLayoutParams.bottomMargin = 0;
                view.setLayoutParams(marginLayoutParams);
                View view4 = this.f197370e;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/ui/tools/ScrollViewHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/tools/ScrollViewHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setTag("no_first");
                nestedScrollView.requestLayout();
                return;
            }
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i16 == iB) {
                return;
            }
            ViewParent parent = view.getParent();
            ((ViewGroup) view.getParent()).removeView(view);
            ((ViewGroup) view2.getParent()).addView(view);
            if ((view2.getParent() instanceof LinearLayout) && (parent instanceof RelativeLayout)) {
                layoutParams = new LinearLayout.LayoutParams(layoutParams);
            }
            layoutParams.topMargin = iB;
        }
        View view5 = this.f197370e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/ui/tools/ScrollViewHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/ui/tools/ScrollViewHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }
}
