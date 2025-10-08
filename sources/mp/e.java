package mp;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import mv0.f;
import mv0.g;
import ph5.c0;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final b f306096a = new b();

    public final void a(g eggList) {
        o.g(eggList, "eggList");
        b bVar = this.f306096a;
        bVar.f182734b.clear();
        LinkedList eggList2 = eggList.f307228d;
        o.f(eggList2, "eggList");
        int i16 = 0;
        for (Object obj : eggList2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            mv0.e eVar = (mv0.e) obj;
            LinkedList<f> keyWords = eVar.f307201d;
            o.f(keyWords, "keyWords");
            for (f fVar : keyWords) {
                String str = fVar.f307221d;
                if (!(str == null || str.length() == 0)) {
                    a aVar = new a(eVar, i16, fVar);
                    bVar.getClass();
                    bVar.b(aVar, 0, new com.tencent.mm.smiley.a(bVar));
                }
            }
            i16 = i17;
        }
    }
}
