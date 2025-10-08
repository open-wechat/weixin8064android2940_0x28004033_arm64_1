package b32;

import android.content.Context;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import pp2.f5;
import tw4.j4;

/* loaded from: classes2.dex */
public final class s implements j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f11607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11608b;

    public s(Context context, String str) {
        this.f11607a = context;
        this.f11608b = str;
    }

    @Override // tw4.j4
    public final void a(ImageView iconIV, ImageView imageView, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(iconIV, "iconIV");
        iconIV.setBackground(null);
        iconIV.setImageDrawable(null);
        iconIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Context context = this.f11607a;
        iconIV.setOutlineProvider(new y45.r1(is4.a.b(context, 4)));
        iconIV.setClipToOutline(true);
        ViewGroup.LayoutParams layoutParams = iconIV.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.f36490c9);
            marginLayoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.f36490c9);
            marginLayoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.f36490c9);
            marginLayoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.f36490c9);
            layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.f36539dj);
            layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.f36532dd);
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        l.f11570a.d(this.f11608b, iconIV, oe2.o1.E);
    }
}
