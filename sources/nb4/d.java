package nb4;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wm4.k4;

/* loaded from: classes13.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f309668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar) {
        super(0);
        this.f309668d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f309668d.f309680e;
        k4 k4Var = rVar.f309720c;
        if (k4Var != null) {
            k4Var.o();
        }
        rVar.c(false);
        rVar.f309722e.clear();
        StringBuilder sb6 = new StringBuilder("VLogRelease release clearCache, ");
        s sVar = rVar.f309723f;
        lm0.c[] cVarArr = sVar.f309729a;
        sb6.append(cVarArr.length);
        sb6.append(", ");
        lm0.c[] cVarArr2 = sVar.f309730b;
        sb6.append(cVarArr2.length);
        m2.j("MicroMsg.VLogScriptTexCache", sb6.toString(), null);
        for (lm0.c cVar : cVarArr) {
            if (cVar != null) {
                cVar.close();
            }
        }
        for (lm0.c cVar2 : cVarArr2) {
            if (cVar2 != null) {
                cVar2.close();
            }
        }
        return f0.f319900a;
    }
}
