package re2;

import qe2.z2;
import rb2.r0;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class q implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f344600a;

    public q(s sVar) {
        this.f344600a = sVar;
    }

    @Override // rb2.r0
    public void a(int i16, int i17, String str, mm1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        if (i16 == 0 && i17 == 0) {
            s sVar = this.f344600a;
            ((z2) sVar.f344604e.a(z2.class)).U3((tr1) resp.getCustom(1));
            ((z2) sVar.f344604e.a(z2.class)).L3(resp);
        }
    }
}
