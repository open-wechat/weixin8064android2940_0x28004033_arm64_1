package p62;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b3 f325171d;

    /* renamed from: e */
    public final /* synthetic */ t21.h f325172e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(b3 b3Var, t21.h hVar) {
        super(0);
        this.f325171d = b3Var;
        this.f325172e = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        tb2.e eVar;
        ArrayList arrayList;
        tb2.e eVar2;
        ArrayList arrayList2;
        t21.c cVar;
        com.tencent.mm.sdk.platformtools.m2.j(this.f325171d.f324635h, "onLinkingDevice mrDevice:" + this.f325172e, null);
        t21.h hVar = this.f325172e;
        if (hVar != null && hVar.f360317a != null) {
            b2 b2Var = this.f325171d.f324634g;
            int size = 0;
            if (b2Var == null || (eVar2 = ((k2) b2Var).f324877d) == null || (arrayList2 = ((h62.i) eVar2.a(h62.i.class)).f259274g) == null) {
                i16 = -1;
            } else {
                t21.h hVar2 = this.f325172e;
                synchronized (arrayList2) {
                    Iterator it = arrayList2.iterator();
                    int i17 = 0;
                    i16 = -1;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        t21.h hVar3 = ((o2) next).f325008a;
                        String str = (hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i;
                        t21.c cVar2 = hVar2.f360317a;
                        if (com.tencent.mm.sdk.platformtools.x8.D0(str, cVar2 != null ? cVar2.f360311i : null)) {
                            i16 = i17;
                        }
                        i17 = i18;
                    }
                }
            }
            if (i16 != -1 && i16 > 0) {
                b2 b2Var2 = this.f325171d.f324634g;
                if (b2Var2 != null && (eVar = ((k2) b2Var2).f324877d) != null && (arrayList = ((h62.i) eVar.a(h62.i.class)).f259274g) != null) {
                    size = arrayList.size();
                }
                if (i16 < size) {
                    this.f325171d.B.notifyItemChanged(i16);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
