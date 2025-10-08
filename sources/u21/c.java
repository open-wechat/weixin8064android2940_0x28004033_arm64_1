package u21;

import java.io.IOException;

/* loaded from: classes8.dex */
public class c implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s21.f f369115d;

    public c(d dVar, s21.f fVar) {
        this.f369115d = fVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        try {
            rVar.a(new k0(false).a(this.f369115d));
            rVar.d();
        } catch (IOException e16) {
            Throwable cause = e16.getCause();
            if (cause == null) {
                cause = new Throwable("Error msg: " + e16.toString());
            }
            rVar.onError(cause);
            r21.b.c("DlnaRepositoryImpl", e16, "");
        }
    }
}
