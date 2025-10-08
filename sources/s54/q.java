package s54;

import android.graphics.Bitmap;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f352081d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ImageView imageView) {
        super(1);
        this.f352081d = imageView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f352081d.setImageBitmap((Bitmap) obj);
        return f0.f319900a;
    }
}
