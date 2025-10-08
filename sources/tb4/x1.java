package tb4;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ d2 f363350d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(d2 d2Var) {
        super(2);
        this.f363350d = d2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        d2 d2Var = this.f363350d;
        ((ImageView) ((oh5.n) d2Var.f363074s).getValue()).setImageBitmap(bitmap);
        ((ImageView) ((oh5.n) d2Var.f363075t).getValue()).setImageBitmap(bitmap);
        return oh5.f0.f319900a;
    }
}
