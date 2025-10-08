package to;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f366096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f366097e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f366098f;

    public r(t tVar, List list, s sVar) {
        this.f366098f = tVar;
        this.f366096d = list;
        this.f366097e = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = new ArrayList(this.f366096d).iterator();
        while (it.hasNext()) {
            uo.a aVar = (uo.a) it.next();
            t.a(this.f366098f.f366101c, aVar);
            s sVar = this.f366097e;
            if (sVar != null) {
                sVar.a(aVar);
            }
        }
    }
}
