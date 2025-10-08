package mr2;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class f extends md0.u {

    /* renamed from: a */
    public final /* synthetic */ h f306327a;

    public f(h hVar) {
        this.f306327a = hVar;
    }

    @Override // md0.u
    public void a(md0.v observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        h hVar = this.f306327a;
        fw4.b bVarA = h.a(hVar, observer, true);
        if (bVarA != null) {
            hVar.getClass();
            ArrayList arrayList = (ArrayList) hVar.f233937d;
            if (arrayList.contains(bVarA)) {
                return;
            }
            arrayList.add(bVarA);
        }
    }
}
