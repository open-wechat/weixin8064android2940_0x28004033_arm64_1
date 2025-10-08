package pw0;

import java.util.ArrayList;
import uw0.o0;

/* loaded from: classes9.dex */
public final class q implements o0 {

    /* renamed from: a */
    public final /* synthetic */ r f331201a;

    public q(r rVar) {
        this.f331201a = rVar;
    }

    @Override // uw0.o0
    public void a(String templateId, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        rw0.e eVar = rw0.e.f350287a;
        if (i16 < rw0.e.f350290d) {
            ArrayList arrayList = (ArrayList) rw0.e.f350289c;
            arrayList.set(i16, Integer.valueOf(((Number) arrayList.get(i16)).intValue() + 1));
        }
        eVar.c(5, this.f331201a.f331220s);
    }
}
