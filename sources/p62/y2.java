package p62;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f325236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f325237e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(t21.h hVar, b3 b3Var) {
        super(0);
        this.f325236d = hVar;
        this.f325237e = b3Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        tb2.e eVar;
        ArrayList arrayList;
        tb2.e eVar2;
        ArrayList arrayList2;
        t21.c cVar;
        t21.h hVar = this.f325236d;
        if (hVar != null && hVar.f360317a != null) {
            b3 b3Var = this.f325237e;
            if (b3Var.C != b3Var.f324639o) {
                b2 b2Var = b3Var.f324634g;
                int size = 0;
                if (b2Var == null || (eVar2 = ((k2) b2Var).f324877d) == null || (arrayList2 = ((h62.i) eVar2.a(h62.i.class)).f259274g) == null) {
                    i16 = -1;
                } else {
                    t21.h hVar2 = this.f325236d;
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
                            o2 o2Var = (o2) next;
                            t21.h hVar3 = o2Var.f325008a;
                            String str = (hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i;
                            t21.c cVar2 = hVar2.f360317a;
                            if (com.tencent.mm.sdk.platformtools.x8.D0(str, cVar2 != null ? cVar2.f360311i : null)) {
                                o2Var.f325008a = hVar2;
                                i16 = i17;
                            }
                            i17 = i18;
                        }
                    }
                }
                b3 b3Var2 = this.f325237e;
                b3Var2.e(b3Var2.f324638n);
                if (i16 != -1 && i16 > 0) {
                    b2 b2Var2 = this.f325237e.f324634g;
                    if (b2Var2 != null && (eVar = ((k2) b2Var2).f324877d) != null && (arrayList = ((h62.i) eVar.a(h62.i.class)).f259274g) != null) {
                        size = arrayList.size();
                    }
                    if (i16 < size) {
                        this.f325237e.B.notifyItemChanged(i16);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
