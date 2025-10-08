package aa4;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final View f2099a;

    /* renamed from: b, reason: collision with root package name */
    public final View f2100b;

    /* renamed from: c, reason: collision with root package name */
    public final View f2101c;

    /* renamed from: d, reason: collision with root package name */
    public final k94.f f2102d;

    /* renamed from: e, reason: collision with root package name */
    public final j f2103e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2104f;

    public k(Context context, View view, j jVar, k94.f fVar, String str) {
        this.f2099a = view;
        this.f2102d = fVar;
        this.f2100b = view.findViewById(R.id.d2p);
        this.f2101c = view.findViewById(R.id.f43658ot0);
        this.f2103e = jVar;
        this.f2104f = str;
        view.setOnClickListener(new i(this));
    }

    public void a(View view, boolean z16, int i16, int i17) {
        View view2;
        Context context = view.getContext();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        int height = view.getHeight();
        int i18 = oj.h(context).x;
        View view3 = this.f2099a;
        view3.measure(0, 0);
        int measuredHeight = view3.getMeasuredHeight();
        int measuredWidth = view3.getMeasuredWidth();
        if (z16) {
            iArr[0] = (i18 - measuredWidth) / 2;
            iArr[1] = iArr2[1] - measuredHeight;
        } else {
            iArr[0] = (i18 - measuredWidth) / 2;
            iArr[1] = iArr2[1] + height;
        }
        iArr[0] = iArr[0] + i16;
        iArr[1] = iArr[1] + i17;
        View view4 = this.f2101c;
        if (view4 != null && (view2 = this.f2100b) != null) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            int width = (iArr3[0] + (view.getWidth() / 2)) - ((int) ((16 * view.getContext().getResources().getDisplayMetrics().density) + 0.5f));
            if (z16) {
                View view5 = this.f2101c;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view5, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow", "showCenter", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow", "showCenter", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view6 = this.f2100b;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view6, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow", "showCenter", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow", "showCenter", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = width;
                view4.setLayoutParams(layoutParams);
            } else {
                View view7 = this.f2101c;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view7, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow", "showCenter", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow", "showCenter", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view8 = this.f2100b;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view8, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow", "showCenter", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow", "showCenter", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view2.getLayoutParams();
                layoutParams2.leftMargin = width;
                view2.setLayoutParams(layoutParams2);
            }
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
        layoutParams3.topMargin = iArr[1];
        view3.setLayoutParams(layoutParams3);
    }
}
