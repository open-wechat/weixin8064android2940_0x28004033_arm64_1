package k82;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k1 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f287188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f287189e;

    public k1(l1 l1Var, ViewGroup viewGroup) {
        this.f287188d = l1Var;
        this.f287189e = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int width;
        Drawable drawable;
        l1 l1Var = this.f287188d;
        l1Var.f287198d.getViewTreeObserver().removeOnPreDrawListener(this);
        l1Var.getClass();
        int i16 = nk.b(a3.f181960a).x;
        ViewGroup viewGroup = this.f287189e;
        int[] iArrS = ah0.v.s(viewGroup);
        int i17 = iArrS[0];
        int i18 = iArrS[1];
        RecyclerView recyclerView = l1Var.f287204j;
        int height = recyclerView.getHeight();
        ImageView imageView = l1Var.f287200f;
        int height2 = i18 - (height + imageView.getHeight());
        int width2 = i17 + (viewGroup.getWidth() / 2);
        int iB = is4.a.b(l1Var.f287195a, 16);
        if (width2 - (recyclerView.getWidth() / 2) < iB) {
            width = iB;
        } else {
            int i19 = i16 - iB;
            width = (recyclerView.getWidth() / 2) + width2 > i19 ? i19 - recyclerView.getWidth() : width2 - (recyclerView.getWidth() / 2);
        }
        PopupWindow popupWindow = l1Var.f287199e;
        popupWindow.dismiss();
        popupWindow.showAtLocation(viewGroup, 51, width, height2);
        popupWindow.setOnDismissListener(new j1(l1Var));
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (width < iB) {
                width = iB;
            }
            marginLayoutParams.leftMargin = width;
            marginLayoutParams.rightMargin = iB;
        }
        Drawable drawable2 = imageView.getDrawable();
        LayerDrawable layerDrawable = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
        if (layerDrawable != null && (drawable = layerDrawable.getDrawable(0)) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor("#CCCFB177"), PorterDuff.Mode.SRC_IN));
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = width2 - (imageView.getWidth() / 2);
        }
        View view = l1Var.f287198d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/KTVGiftBatchSelectPanelWidget", "adjustWidget", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/gift/widget/KTVGiftBatchSelectPanelWidget", "adjustWidget", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        return true;
    }
}
