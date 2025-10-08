package wa2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f390107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f390108e;

    public b0(c0 c0Var, y yVar) {
        this.f390107d = c0Var;
        this.f390108e = yVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        c0 c0Var = this.f390107d;
        c0Var.f390113d.getViewTreeObserver().removeOnPreDrawListener(this);
        c0Var.getClass();
        y yVar = this.f390108e;
        View view = yVar.f390196a;
        int i16 = nk.b(a3.f181960a).x;
        int[] iArrS = ah0.v.s(view);
        int width = iArrS[0];
        int height = iArrS[1] + view.getHeight();
        int width2 = (view.getWidth() / 2) + width;
        int iB = is4.a.b(c0Var.f390110a, 16);
        z zVar = z.f390198d;
        z zVar2 = yVar.f390197b;
        View view2 = c0Var.f390116g;
        if (zVar2 == zVar) {
            if ((i16 - width) - iB <= view2.getWidth()) {
                width = (i16 - view2.getWidth()) - iB;
            }
        } else if (width2 - (view2.getWidth() / 2) < iB) {
            width = iB;
        } else {
            int i17 = i16 - iB;
            width = (view2.getWidth() / 2) + width2 > i17 ? i17 - view2.getWidth() : width2 - (view2.getWidth() / 2);
        }
        PopupWindow popupWindow = c0Var.f390114e;
        popupWindow.dismiss();
        popupWindow.showAtLocation(view, 51, width, height);
        popupWindow.setOnDismissListener(a0.f390095d);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (width < iB) {
                width = iB;
            }
            marginLayoutParams.leftMargin = width;
            marginLayoutParams.rightMargin = iB;
        }
        ImageView imageView = c0Var.f390115f;
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = width2 - (imageView.getWidth() / 2);
        }
        View view3 = c0Var.f390113d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment", "adjustWidget", "(Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment", "adjustWidget", "(Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        return true;
    }
}
