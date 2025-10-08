package fd;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b extends x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f227816a;

    public b(e eVar) {
        this.f227816a = eVar;
    }

    @Override // fd.x
    public void a() {
        e eVar = this.f227816a;
        eVar.f227831g = true;
        LinkedList linkedList = eVar.f227830f;
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = eVar.f227830f.iterator();
        while (it.hasNext()) {
            eVar.b((String) it.next());
        }
    }
}
