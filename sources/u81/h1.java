package u81;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class h1 extends gi5.b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k1 f371348b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(Object obj, k1 k1Var) {
        super(obj);
        this.f371348b = k1Var;
    }

    @Override // gi5.b
    public void b(ki5.v property, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(property, "property");
        t21.h hVar = (t21.h) obj2;
        if (kotlin.jvm.internal.o.b((t21.h) obj, hVar) || hVar.f360317a == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new l1(r4.G(), hVar, 2));
        Iterator it = this.f371348b.f371372d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            i iVar = (i) it.next();
            iVar.f371350b = false;
            iVar.f371352d = false;
            t21.c cVar = iVar.f371349a.f360317a;
            String str = cVar != null ? cVar.f360311i : null;
            t21.c cVar2 = this.f371348b.b().f360317a;
            if (kotlin.jvm.internal.o.b(str, cVar2 != null ? cVar2.f360311i : null)) {
                iVar.f371352d = true;
                iVar.f371351c = false;
                iVar.f371350b = true;
            }
        }
        for (i iVar2 : this.f371348b.f371373e) {
            iVar2.f371350b = false;
            iVar2.f371352d = false;
            t21.c cVar3 = iVar2.f371349a.f360317a;
            String str2 = cVar3 != null ? cVar3.f360311i : null;
            t21.c cVar4 = this.f371348b.b().f360317a;
            if (kotlin.jvm.internal.o.b(str2, cVar4 != null ? cVar4.f360311i : null)) {
                iVar2.f371352d = true;
                iVar2.f371351c = false;
                iVar2.f371350b = true;
            }
        }
        di5.a aVar = this.f371348b.f371374f;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
