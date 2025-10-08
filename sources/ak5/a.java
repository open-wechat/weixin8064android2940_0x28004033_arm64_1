package ak5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import ph5.d0;
import ti5.l2;
import wi5.s1;

/* loaded from: classes14.dex */
public class a implements tk5.d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4099a = new a();

    @Override // tk5.d
    public Iterable a(Object obj) {
        int i16 = f.f4105a;
        Collection collectionI = ((s1) ((l2) obj)).i();
        ArrayList arrayList = new ArrayList(d0.q(collectionI, 10));
        Iterator it = ((ArrayList) collectionI).iterator();
        while (it.hasNext()) {
            arrayList.add(((s1) ((l2) it.next())).a());
        }
        return arrayList;
    }
}
