package ni5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k1 f311737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(k1 k1Var) {
        super(0);
        this.f311737d = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        k1 k1Var = this.f311737d;
        Collection collectionK = k1Var.k();
        ArrayList arrayList = new ArrayList(ph5.d0.q(collectionK, 10));
        Iterator it = collectionK.iterator();
        while (it.hasNext()) {
            arrayList.add(new y1(k1Var, (ti5.l) it.next()));
        }
        return arrayList;
    }
}
