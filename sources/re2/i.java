package re2;

import android.os.Bundle;
import qe2.z2;
import rb2.r0;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class i implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f344591a;

    public i(s sVar) {
        this.f344591a = sVar;
    }

    @Override // rb2.r0
    public void a(int i16, int i17, String str, mm1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        s sVar = this.f344591a;
        if (i16 == 0 && i17 == 0) {
            ((z2) sVar.f344604e.a(z2.class)).U3((tr1) resp.getCustom(1));
            ((z2) sVar.f344604e.a(z2.class)).L3(resp);
        }
        aj0.c.e(sVar.f344605f, aj0.b.f3771j3, null, 2, null);
        aj0.c cVar = sVar.f344605f;
        aj0.b bVar = aj0.b.f3764h3;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_LOTTERY_CARD_SHOW_STATUS", false);
        cVar.statusChange(bVar, bundle);
    }
}
