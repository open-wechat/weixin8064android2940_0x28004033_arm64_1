package db3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f209788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ImageView imageView) {
        super(1);
        this.f209788d = imageView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ah0.v.V(new h(this.f209788d, (Bitmap) obj));
        return f0.f319900a;
    }
}
