package a6;

import java.util.List;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f1338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f1339e;

    public e(f fVar, List list) {
        this.f1339e = fVar;
        this.f1338d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (y5.a aVar : this.f1338d) {
            Object obj = this.f1339e.f1345e;
            z5.d dVar = (z5.d) aVar;
            dVar.f441931b = obj;
            dVar.d(dVar.f441933d, obj);
        }
    }
}
