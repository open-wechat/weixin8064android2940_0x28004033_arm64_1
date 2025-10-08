package d84;

import com.tencent.mm.sdk.platformtools.m2;
import y64.f0;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f209049d;

    /* renamed from: e */
    public final /* synthetic */ String f209050e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, String str) {
        super(0);
        this.f209049d = qVar;
        this.f209050e = str;
    }

    @Override // di5.a
    public Object invoke() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = this.f209049d;
        e84.h hVar = qVar.f209072u;
        if (hVar != null) {
            hVar.h(true);
        }
        ((f0) qVar.f209053b).stop();
        de5.c cVar = qVar.f209059h;
        if (cVar != null) {
            cVar.cancel(false);
        }
        qVar.f209059h = null;
        m2.j(qVar.f209070s, "call stop cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", " + this.f209050e, null);
        return oh5.f0.f319900a;
    }
}
