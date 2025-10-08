package bd;

import com.tencent.magicbrush.MagicBrush;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f14186d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(0);
        this.f14186d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f14186d;
        synchronized (gVar) {
            if (gVar.f14190c == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            MagicBrush magicBrush = gVar.f14190c;
            o.d(magicBrush);
            magicBrush.r();
            gVar.f14190c = null;
        }
        return f0.f319900a;
    }
}
