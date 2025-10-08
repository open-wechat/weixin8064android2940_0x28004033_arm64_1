package md2;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f304174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(View view) {
        super(1);
        this.f304174d = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap it = (Bitmap) obj;
        kotlin.jvm.internal.o.g(it, "it");
        k4 k4Var = k4.f304092a;
        View view = this.f304174d;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap(it);
        } else {
            view.setBackgroundDrawable(new defpackage.a(it));
        }
        return oh5.f0.f319900a;
    }
}
