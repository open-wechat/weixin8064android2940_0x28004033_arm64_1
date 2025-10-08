package sw0;

import java.util.List;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ tw0.b f359402d;

    public k(tw0.b bVar) {
        this.f359402d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tw0.b bVar = this.f359402d;
        bVar.hashCode();
        o oVar = o.f359407a;
        List list = (List) o.f359409c.get(bVar.b());
        if (list != null) {
            list.remove(bVar);
        }
    }
}
