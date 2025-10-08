package xh0;

import android.graphics.Point;
import com.tencent.mm.ui.nk;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f423664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar) {
        super(0);
        this.f423664d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        Point pointB = nk.b(this.f423664d.f423675d);
        return Integer.valueOf(pointB.x * pointB.y);
    }
}
