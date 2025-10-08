package u21;

import java.io.IOException;

/* loaded from: classes8.dex */
public class b implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s21.d f369112d;

    public b(d dVar, s21.d dVar2) {
        this.f369112d = dVar2;
    }

    @Override // tn5.b
    public void call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        try {
            if (k0.f369149d == null) {
                synchronized (d.class) {
                    if (k0.f369149d == null) {
                        k0.f369149d = new k0(true);
                    }
                }
            }
            k0.f369149d.b(this.f369112d);
            rVar.d();
        } catch (IOException e16) {
            rVar.onError(e16.getCause());
            r21.b.c("DlnaRepositoryImpl", e16, "");
        }
    }
}
