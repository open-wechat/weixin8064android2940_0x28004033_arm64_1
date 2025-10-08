package e33;

import di5.q;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a implements q {

    /* renamed from: d */
    public final /* synthetic */ b f218301d;

    public a(b bVar) {
        this.f218301d = bVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        pk0.a errCode = (pk0.a) obj;
        String errMsg = (String) obj2;
        o.g(errCode, "errCode");
        o.g(errMsg, "errMsg");
        pk0.a aVar = pk0.a.f327853d;
        b bVar = this.f218301d;
        if (errCode == aVar) {
            bVar.r().invoke(bVar.k());
        } else {
            bVar.r().invoke(bVar.h(2, errMsg));
        }
        return f0.f319900a;
    }
}
