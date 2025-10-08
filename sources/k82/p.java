package k82;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class p implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f287221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f287222e;

    public p(q qVar, ViewGroup viewGroup) {
        this.f287221d = qVar;
        this.f287222e = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int width;
        Drawable drawable;
        q qVar = this.f287221d;
        qVar.f287226d.getViewTreeObserver().removeOnPreDrawListener(this);
        qVar.getClass();
        ViewGroup attachView = this.f287222e;
        kotlin.jvm.internal.o.g(attachView, "attachView");
        int i16 = nk.b(a3.f181960a).x;
        int[] iArrS = ah0.v.s(attachView);
        int i17 = iArrS[1];
        RecyclerView recyclerView = qVar.f287231i;
        int height = recyclerView.getHeight();
        ImageView imageView = qVar.f287227e;
        int height2 = i17 - (height + imageView.getHeight());
        int width2 = iArrS[0] + (attachView.getWidth() / 2);
        Context context = qVar.f287223a;
        int iB = is4.a.b(context, 16);
        if (width2 - (recyclerView.getWidth() / 2) < iB) {
            width = iB;
        } else {
            int i18 = i16 - iB;
            width = (recyclerView.getWidth() / 2) + width2 > i18 ? i18 - recyclerView.getWidth() : width2 - (recyclerView.getWidth() / 2);
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (width < iB) {
                width = iB;
            }
            marginLayoutParams.leftMargin = width;
            marginLayoutParams.topMargin = height2;
            marginLayoutParams.rightMargin = iB;
        }
        Drawable drawable2 = imageView.getDrawable();
        LayerDrawable layerDrawable = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
        if (layerDrawable != null && (drawable = layerDrawable.getDrawable(0)) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(context.getResources().getColor(R.color.f35889ol), PorterDuff.Mode.SRC_IN));
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = width2 - (imageView.getWidth() / 2);
        }
        View view = qVar.f287226d;
        view.requestLayout();
        view.post(new o(qVar));
        return true;
    }
}
