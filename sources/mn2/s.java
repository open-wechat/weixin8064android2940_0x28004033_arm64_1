package mn2;

import android.view.Surface;
import oh5.f0;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f305985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(0);
        this.f305985d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f305985d;
        di5.l lVar = tVar.f305992g;
        if (lVar != null) {
            Surface surface = tVar.f305993h;
            kotlin.jvm.internal.o.d(surface);
            lVar.invoke(surface);
        }
        return f0.f319900a;
    }
}
