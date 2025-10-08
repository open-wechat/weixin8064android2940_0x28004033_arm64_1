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
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ c f287115d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f287116e;

    public b(c cVar, ViewGroup viewGroup) {
        this.f287115d = cVar;
        this.f287116e = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        Drawable drawable;
        c cVar = this.f287115d;
        cVar.f287121c.getViewTreeObserver().removeOnPreDrawListener(this);
        cVar.getClass();
        int i16 = nk.b(a3.f181960a).x;
        ViewGroup viewGroup = this.f287116e;
        int[] iArrS = ah0.v.s(viewGroup);
        int i17 = iArrS[1];
        View view = cVar.f287121c;
        int height = (i17 - view.getHeight()) + cVar.b();
        int width = iArrS[0] + (viewGroup.getWidth() / 2);
        Context context = cVar.f287119a;
        int iB = is4.a.b(context, 16);
        if (width - (view.getWidth() / 2) >= iB) {
            int i18 = i16 - iB;
            iB = (view.getWidth() / 2) + width > i18 ? i18 - view.getWidth() : width - (view.getWidth() / 2);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = iB;
            marginLayoutParams.topMargin = height;
        }
        ImageView imageView = cVar.f287122d;
        Drawable drawable2 = imageView.getDrawable();
        LayerDrawable layerDrawable = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
        if (layerDrawable != null && (drawable = layerDrawable.getDrawable(0)) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(context.getResources().getColor(R.color.om), PorterDuff.Mode.SRC_IN));
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = (width - (imageView.getWidth() / 2)) - iB;
        }
        ah0.v.T(100L, new a(cVar));
        view.requestLayout();
        return true;
    }
}
