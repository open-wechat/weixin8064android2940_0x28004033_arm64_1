package t42;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* loaded from: classes2.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f361194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f361195e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(View view, View view2) {
        super(1);
        this.f361194d = view;
        this.f361195e = view2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Drawable background = this.f361194d.getBackground();
        kotlin.jvm.internal.o.e(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background).setColor(iIntValue);
        Drawable background2 = this.f361195e.getBackground();
        kotlin.jvm.internal.o.e(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background2).setColor(iIntValue);
        return oh5.f0.f319900a;
    }
}
