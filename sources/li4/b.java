package li4;

import java.lang.ref.WeakReference;
import ji4.o0;

/* loaded from: classes9.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f298302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f298302d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        fi4.h hVar;
        WeakReference weakReference = this.f298302d.f298303g;
        d dVar = (d) weakReference.get();
        if (dVar == null || (hVar = ((o0) dVar).f280296a) == null) {
            hVar = new fi4.h("");
        }
        return new i(weakReference, hVar);
    }
}
