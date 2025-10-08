package d84;

import com.tencent.mm.sdk.platformtools.m2;
import y64.f0;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f209029d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(q qVar) {
        super(0);
        this.f209029d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = this.f209029d;
        qVar.f209062k = true;
        ((f0) qVar.f209053b).pause();
        e84.h hVar = qVar.f209072u;
        if (hVar != null) {
            hVar.h(false);
        }
        de5.c cVar = qVar.f209059h;
        if (cVar != null) {
            cVar.cancel(false);
        }
        qVar.f209059h = null;
        m2.j(qVar.f209070s, "call pause cost " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return oh5.f0.f319900a;
    }
}
