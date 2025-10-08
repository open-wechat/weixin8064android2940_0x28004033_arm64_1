package sw0;

import java.util.List;

/* loaded from: classes13.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f359401d;

    public j(long j16) {
        this.f359401d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tw0.b bVar = (tw0.b) o.f359410d.remove(Long.valueOf(this.f359401d));
        if (bVar != null) {
            bVar.toString();
            o oVar = o.f359407a;
            List list = (List) o.f359409c.get(bVar.b());
            if (list != null) {
                list.remove(bVar);
            }
            bVar.a();
        }
    }
}
