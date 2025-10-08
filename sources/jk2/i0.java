package jk2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import pp2.u5;

/* loaded from: classes2.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ImageView f280568d;

    /* renamed from: e */
    public final /* synthetic */ m0 f280569e;

    /* renamed from: f */
    public final /* synthetic */ u5 f280570f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(ImageView imageView, m0 m0Var, u5 u5Var) {
        super(2);
        this.f280568d = imageView;
        this.f280569e = m0Var;
        this.f280570f = u5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String url = (String) obj;
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g(url, "url");
        ImageView imageView = this.f280568d;
        if (bitmap != null) {
            imageView.setAlpha(0.8f);
            imageView.setImageDrawable(new BitmapDrawable(imageView.getResources(), bitmap));
        } else {
            imageView.setAlpha(1.0f);
            this.f280569e.hb(imageView, this.f280570f);
        }
        return oh5.f0.f319900a;
    }
}
