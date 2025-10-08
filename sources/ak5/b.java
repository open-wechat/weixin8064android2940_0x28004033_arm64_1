package ak5;

import java.util.Collection;
import ph5.p0;

/* loaded from: classes14.dex */
public class b implements tk5.d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4100a;

    public b(boolean z16) {
        this.f4100a = z16;
    }

    @Override // tk5.d
    public Iterable a(Object obj) {
        ti5.d dVarA = (ti5.d) obj;
        if (this.f4100a) {
            dVarA = dVarA != null ? dVarA.a() : null;
        }
        Collection collectionI = dVarA != null ? dVarA.i() : null;
        return collectionI == null ? p0.f327427d : collectionI;
    }
}
