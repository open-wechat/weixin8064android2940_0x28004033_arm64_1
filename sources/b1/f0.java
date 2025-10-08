package b1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f10658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f10659e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(k1 k1Var, y1 y1Var) {
        super(1);
        this.f10658d = k1Var;
        this.f10659e = y1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i1 i1VarB = this.f10658d.b(((i2) obj).f10706a);
        List list = i1VarB.f10705b;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i16 = i1VarB.f10704a;
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            int i19 = (int) ((d) list.get(i18)).f10628a;
            arrayList.add(new oh5.l(Integer.valueOf(i16), ((x1) this.f10659e.f10866g).invoke(Integer.valueOf(i17), Integer.valueOf(i19))));
            i16++;
            i17 += i19;
        }
        return arrayList;
    }
}
