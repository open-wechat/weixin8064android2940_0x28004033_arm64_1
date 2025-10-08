package sm1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.br;
import wq4.p43;
import wq4.y50;

/* loaded from: classes4.dex */
public final class n0 extends k {

    /* renamed from: n, reason: collision with root package name */
    public int f357399n;

    /* renamed from: o, reason: collision with root package name */
    public p43 f357400o;

    /* renamed from: i, reason: collision with root package name */
    public final int f357397i = 10;

    /* renamed from: m, reason: collision with root package name */
    public final int f357398m = 5;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f357401p = new ArrayList();

    public n0() {
        this.f357381g.postValue(o0.f357404e);
    }

    @Override // sm1.k
    public void A3(c65.b keeper) {
        kotlin.jvm.internal.o.g(keeper, "keeper");
        androidx.lifecycle.j0 j0Var = this.f357381g;
        o0 o0Var = (o0) j0Var.getValue();
        o0 o0Var2 = o0.f357405f;
        if (o0Var == o0Var2 || o0Var == o0.f357406g) {
            return;
        }
        j0Var.postValue(o0Var2);
        int size = this.f357399n;
        ArrayList arrayList = this.f357401p;
        if (size <= 0) {
            size = arrayList.size() > 0 ? arrayList.size() + 0 : 0;
        }
        int i16 = this.f357397i;
        if (size < i16) {
            size = i16;
        }
        int i17 = size + this.f357398m;
        arrayList.clear();
        lm1.b bVar = new lm1.b(0L, i17, 1);
        bVar.f66560i = true;
        ma5.g gVarJ = bVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new k0(this)).m(keeper);
    }

    @Override // sm1.k
    public void B3() {
        p43 p43Var;
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_CARD_COUPON_HISTORY_LIST_STRING_SYNC, "");
        if (str == null || str.length() == 0) {
            p43Var = null;
        } else {
            p43Var = new p43();
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            try {
                p43Var.parseFrom(bytes);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (p43Var != null) {
            this.f357378d.postValue(p43Var.f407066i);
            y50 items_list = p43Var.f407067m;
            kotlin.jvm.internal.o.f(items_list, "items_list");
            ArrayList arrayListF3 = F3(items_list, false);
            this.f357399n = arrayListF3 != null ? arrayListF3.size() : 0;
            this.f357380f.postValue(arrayListF3);
        }
    }

    @Override // sm1.k
    public void C3(a cardDataModel) {
        o0 o0Var;
        kotlin.jvm.internal.o.g(cardDataModel, "cardDataModel");
        br brVar = cardDataModel.f357319c;
        if (brVar != null) {
            m2.j("MicroMsg.HistoryCardListViewModel", "do delete card: %s", brVar.f395851d);
            androidx.lifecycle.j0 j0Var = this.f357381g;
            o0 o0Var2 = (o0) j0Var.getValue();
            if (o0Var2 == o0.f357405f || o0Var2 == (o0Var = o0.f357406g)) {
                return;
            }
            this.f357382h.postValue(Boolean.TRUE);
            j0Var.postValue(o0Var);
            String user_card_id = brVar.f395851d;
            kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
            new lm1.e(user_card_id).j().s(new l0(this, o0Var2, cardDataModel));
        }
    }

    @Override // sm1.k
    public void D3(c65.b keeper) {
        kotlin.jvm.internal.o.g(keeper, "keeper");
        androidx.lifecycle.j0 j0Var = this.f357381g;
        o0 o0Var = (o0) j0Var.getValue();
        o0 o0Var2 = o0.f357405f;
        if (o0Var == o0Var2 || o0Var == o0.f357406g || o0Var == o0.f357408i) {
            return;
        }
        j0Var.postValue(o0Var2);
        int i16 = this.f357399n;
        long j16 = 0;
        int i17 = this.f357397i;
        if (i16 > 0) {
            if (i16 >= i17) {
                i17 = i16;
            }
            i17 += i16;
        } else {
            p43 p43Var = this.f357400o;
            if (p43Var != null) {
                j16 = p43Var.f407064g;
            }
        }
        lm1.b bVar = new lm1.b(j16, i17, 1);
        bVar.f66560i = true;
        ma5.g gVarJ = bVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new m0(this)).m(keeper);
    }

    @Override // sm1.k
    public void E3() {
        p43 p43Var = this.f357400o;
        if (p43Var != null) {
            y50 y50Var = new y50();
            ArrayList arrayList = this.f357401p;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    br brVar = ((a) it.next()).f357319c;
                    if (brVar != null) {
                        y50Var.f414937e.add(brVar);
                    }
                }
            }
            p43Var.f407067m = y50Var;
            ah0.v.J(null, new jm1.c(p43Var));
        }
    }

    public final ArrayList F3(y50 y50Var, boolean z16) {
        if (y50Var == null) {
            return null;
        }
        ArrayList arrayList = !z16 ? new ArrayList() : this.f357401p;
        Iterator it = y50Var.f414937e.iterator();
        while (it.hasNext()) {
            br brVar = (br) it.next();
            a aVar = new a();
            aVar.f357319c = brVar;
            if (brVar.f395858n == 1) {
                aVar.f357317a = 5;
            } else {
                aVar.f357317a = 3;
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }
}
