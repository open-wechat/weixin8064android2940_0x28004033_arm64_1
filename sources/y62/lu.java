package y62;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class lu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ tu f431211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu(tu tuVar) {
        super(0);
        this.f431211d = tuVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        xd2.p pVarM3 = ((zd2.d4) this.f431211d.business(zd2.d4.class)).M3();
        l92.h hVar = new l92.h(0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, false, 0, 0, 0L, 2032, null);
        hVar.f296835e = 1;
        linkedList.add(new l92.a(pVarM3, hVar));
        int i16 = 1;
        while (i16 < 9) {
            l92.h hVar2 = new l92.h(0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, false, 0, 0, 0L, 2032, null);
            i16++;
            hVar2.f296835e = i16;
            hVar2.f296838h = true;
            linkedList.add(new l92.a(null, hVar2));
        }
        return linkedList;
    }
}
