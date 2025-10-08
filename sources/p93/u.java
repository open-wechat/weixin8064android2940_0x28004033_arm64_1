package p93;

import android.graphics.Bitmap;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f325877d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ImageView imageView) {
        super(2);
        this.f325877d = imageView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        mj0.n viewWeakHolder = (mj0.n) obj;
        kotlin.jvm.internal.o.g(viewWeakHolder, "viewWeakHolder");
        ah0.v.V(new t((Bitmap) obj2, this.f325877d));
        return f0.f319900a;
    }
}
