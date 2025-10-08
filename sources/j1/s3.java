package j1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k1.d f275788d;

    /* renamed from: e */
    public final /* synthetic */ p1 f275789e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(k1.d dVar, p1 p1Var) {
        super(0);
        this.f275788d = dVar;
        this.f275789e = p1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = this.f275788d.iterator();
        while (true) {
            k1.c cVar = (k1.c) it;
            if (!cVar.hasNext()) {
                return oh5.f0.f319900a;
            }
            ((j1) this.f275789e).r(cVar.next());
        }
    }
}
