package tr0;

import android.graphics.Paint;
import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes3.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f366719d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f366719d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(((Number) ((n) this.f366719d.f366724e).getValue()).intValue());
        return paint;
    }
}
