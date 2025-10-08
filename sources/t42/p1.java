package t42;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* loaded from: classes2.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f361151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f361152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f361153f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(View view, View view2, View view3) {
        super(1);
        this.f361151d = view;
        this.f361152e = view2;
        this.f361153f = view3;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Drawable background = this.f361151d.getBackground();
        kotlin.jvm.internal.o.e(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background).setColor(iIntValue);
        Drawable background2 = this.f361152e.getBackground();
        kotlin.jvm.internal.o.e(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background2).setColor(iIntValue);
        Drawable background3 = this.f361153f.getBackground();
        kotlin.jvm.internal.o.e(background3, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background3).setColor(iIntValue);
        return oh5.f0.f319900a;
    }
}
