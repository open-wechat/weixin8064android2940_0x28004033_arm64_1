package c24;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f19249d;

    /* renamed from: e */
    public final /* synthetic */ j1 f19250e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(boolean z16, j1 j1Var) {
        super(0);
        this.f19249d = z16;
        this.f19250e = j1Var;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f19250e;
        boolean z16 = this.f19249d;
        if (z16) {
            int size = j1Var.f19175i.size();
            int i16 = j1Var.f19179p;
            if (i16 >= 0 && i16 < size) {
                ArrayList arrayList = j1Var.f19175i;
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                int i17 = j1Var.f19180q;
                if (i17 >= 0 && i17 < size2) {
                    arrayList2.remove(i17);
                    ArrayList arrayList3 = j1Var.f19184u;
                    Object obj2 = arrayList3.get(j1Var.f19179p);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    String str = (String) obj2;
                    j1Var.o(str, arrayList2);
                    if (arrayList2.isEmpty()) {
                        arrayList.remove(arrayList2);
                        arrayList3.remove(j1Var.f19179p);
                        j1Var.f19176m.remove(j1Var.f19179p);
                        j1Var.f19177n.remove(str);
                    }
                }
            }
        }
        ((j24.a1) j1Var.f19172f).b(z16);
        j1Var.f19179p = -1;
        j1Var.f19180q = -1;
        return oh5.f0.f319900a;
    }
}
