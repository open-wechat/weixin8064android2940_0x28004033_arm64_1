package p62;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f325187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f325188e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(t21.h hVar, b3 b3Var) {
        super(0);
        this.f325187d = hVar;
        this.f325188e = b3Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        tb2.e eVar;
        ArrayList arrayList;
        tb2.e eVar2;
        ArrayList arrayList2;
        tb2.e eVar3;
        ArrayList arrayList3;
        tb2.e eVar4;
        ArrayList arrayList4;
        t21.c cVar;
        t21.h hVar = this.f325187d;
        if (hVar != null && hVar.f360317a != null) {
            b3 b3Var = this.f325188e;
            if (b3Var.C != b3Var.f324639o) {
                b2 b2Var = b3Var.f324634g;
                boolean z16 = false;
                if (b2Var == null || (eVar4 = ((k2) b2Var).f324877d) == null || (arrayList4 = ((h62.i) eVar4.a(h62.i.class)).f259274g) == null) {
                    i16 = -1;
                } else {
                    t21.h hVar2 = this.f325187d;
                    synchronized (arrayList4) {
                        Iterator it = arrayList4.iterator();
                        i16 = -1;
                        int i17 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i18 = i17 + 1;
                            String str = null;
                            if (i17 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            o2 o2Var = (o2) next;
                            t21.c cVar2 = hVar2.f360317a;
                            String str2 = cVar2 != null ? cVar2.f360311i : null;
                            t21.h hVar3 = o2Var.f325008a;
                            if (hVar3 != null && (cVar = hVar3.f360317a) != null) {
                                str = cVar.f360311i;
                            }
                            if (com.tencent.mm.sdk.platformtools.x8.D0(str2, str)) {
                                i16 = i17;
                            }
                            i17 = i18;
                        }
                    }
                }
                if (i16 != -1 && i16 > 0) {
                    b2 b2Var2 = this.f325188e.f324634g;
                    if (i16 < ((b2Var2 == null || (eVar3 = ((k2) b2Var2).f324877d) == null || (arrayList3 = ((h62.i) eVar3.a(h62.i.class)).f259274g) == null) ? 0 : arrayList3.size())) {
                        b2 b2Var3 = this.f325188e.f324634g;
                        if (b2Var3 != null && (eVar2 = ((k2) b2Var3).f324877d) != null && (arrayList2 = ((h62.i) eVar2.a(h62.i.class)).f259274g) != null) {
                        }
                        this.f325188e.B.notifyItemRemoved(i16);
                    }
                }
                b2 b2Var4 = this.f325188e.f324634g;
                if (b2Var4 != null && (eVar = ((k2) b2Var4).f324877d) != null && (arrayList = ((h62.i) eVar.a(h62.i.class)).f259274g) != null && arrayList.isEmpty()) {
                    z16 = true;
                }
                if (z16) {
                    b3 b3Var2 = this.f325188e;
                    b3Var2.e(b3Var2.f324637m);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
