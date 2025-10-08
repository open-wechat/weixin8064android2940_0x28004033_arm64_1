package mq0;

import androidx.lifecycle.k0;
import com.tencent.maas.base.MJID;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ph5.d0;

/* loaded from: classes12.dex */
public final class g implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f306218d;

    public g(h hVar) {
        this.f306218d = hVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        nq0.c cVar = (nq0.c) obj;
        Objects.toString(cVar);
        List list = cVar.f313312b;
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((nq0.b) it.next()).f313308a);
        }
        h hVar = this.f306218d;
        f fVar = hVar.f306222d;
        fVar.getClass();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            fVar.f306209p.remove((MJID) it5.next());
        }
        f fVar2 = hVar.f306222d;
        fVar2.f306210q = true;
        fVar2.f306212s.markSequenceMapperDirty();
        fVar2.b();
    }
}
