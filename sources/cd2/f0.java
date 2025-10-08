package cd2;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f22980d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ImageView imageView) {
        super(1);
        this.f22980d = imageView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f22980d.setImageBitmap((Bitmap) obj);
        return oh5.f0.f319900a;
    }
}
