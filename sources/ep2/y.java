package ep2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes6.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f223008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var) {
        super(1);
        this.f223008d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ImageView imageView = this.f223008d.f222943g;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        return f0.f319900a;
    }
}
