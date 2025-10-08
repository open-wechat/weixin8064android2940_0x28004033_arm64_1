package kw1;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ww1.b f294346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f294347e;

    public e(f fVar, ww1.b bVar) {
        this.f294347e = fVar;
        this.f294346d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ww1.b bVar = this.f294346d;
        if (bVar.f417766g == 0) {
            rw1.a aVar = this.f294347e.f294354m;
            String str = bVar.f417760a;
            if (ym5.l.e(str)) {
                aVar.getClass();
                return;
            }
            synchronized (aVar.f350291a) {
                ((HashMap) aVar.f350291a).remove(str);
                aVar.a();
            }
        }
    }
}
