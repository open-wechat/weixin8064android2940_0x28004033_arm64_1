package ao2;

import android.graphics.Paint;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f8238d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f8238d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint(1);
        paint.setColor(this.f8238d.f8243d);
        return paint;
    }
}
