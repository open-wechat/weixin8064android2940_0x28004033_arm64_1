package l23;

import java.util.Collection;
import java.util.HashSet;
import ph5.p1;

/* loaded from: classes8.dex */
public abstract class q extends o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String instanceName) {
        super(instanceName);
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
    }

    public abstract Collection A();

    @Override // l23.o
    public final Collection x() {
        HashSet hashSetB = p1.b(l());
        Collection collectionA = A();
        if (collectionA != null) {
            hashSetB.addAll(collectionA);
        }
        return hashSetB;
    }
}
