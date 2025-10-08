package sm1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.br;
import wq4.f93;

/* loaded from: classes4.dex */
public final class o1 extends k {

    /* renamed from: n, reason: collision with root package name */
    public int f357414n;

    /* renamed from: o, reason: collision with root package name */
    public f93 f357415o;

    /* renamed from: i, reason: collision with root package name */
    public final int f357412i = 10;

    /* renamed from: m, reason: collision with root package name */
    public final int f357413m = 5;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f357416p = new ArrayList();

    public o1() {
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
        int size = this.f357414n;
        ArrayList arrayList = this.f357416p;
        if (size <= 0) {
            size = arrayList.size() > 0 ? arrayList.size() + 0 : 0;
        }
        int i16 = this.f357412i;
        if (size < i16) {
            size = i16;
        }
        int i17 = size + this.f357413m;
        arrayList.clear();
        lm1.d dVar = new lm1.d(0L, i17);
        dVar.f66560i = true;
        ma5.g gVarJ = dVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new l1(this)).m(keeper);
    }

    @Override // sm1.k
    public void B3() {
        f93 f93Var;
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_CARD_MEMBER_CARD_HISTORY_STRING_SYNC, "");
        if (str == null || str.length() == 0) {
            f93Var = null;
        } else {
            f93Var = new f93();
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            try {
                f93Var.parseFrom(bytes);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (f93Var != null) {
            this.f357378d.postValue(f93Var.f398888i);
            LinkedList items = f93Var.f398889m;
            kotlin.jvm.internal.o.f(items, "items");
            ArrayList arrayListF3 = F3(items, false);
            this.f357414n = arrayListF3 != null ? arrayListF3.size() : 0;
            this.f357380f.postValue(arrayListF3);
        }
    }

    @Override // sm1.k
    public void C3(a cardDataModel) {
        o0 o0Var;
        kotlin.jvm.internal.o.g(cardDataModel, "cardDataModel");
        br brVar = cardDataModel.f357319c;
        if (brVar != null) {
            m2.j("MicroMsg.MemberHistoryCardListViewModel", "do delete card: %s", brVar.f395851d);
            androidx.lifecycle.j0 j0Var = this.f357381g;
            o0 o0Var2 = (o0) j0Var.getValue();
            if (o0Var2 == o0.f357405f || o0Var2 == (o0Var = o0.f357406g)) {
                return;
            }
            this.f357382h.postValue(Boolean.TRUE);
            j0Var.postValue(o0Var);
            String user_card_id = brVar.f395851d;
            kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
            new jm1.i(user_card_id).j().s(new m1(this, o0Var2, cardDataModel));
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
        int i16 = this.f357414n;
        long j16 = 0;
        int i17 = this.f357412i;
        if (i16 > 0) {
            if (i16 >= i17) {
                i17 = i16;
            }
            i17 += i16;
        } else {
            f93 f93Var = this.f357415o;
            if (f93Var != null) {
                j16 = f93Var.f398886g;
            }
        }
        lm1.d dVar = new lm1.d(j16, i17);
        dVar.f66560i = true;
        ma5.g gVarJ = dVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new n1(this)).m(keeper);
    }

    @Override // sm1.k
    public void E3() {
        f93 f93Var = this.f357415o;
        if (f93Var != null) {
            LinkedList linkedList = new LinkedList();
            ArrayList arrayList = this.f357416p;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    br brVar = ((a) it.next()).f357319c;
                    if (brVar != null) {
                        linkedList.add(brVar);
                    }
                }
            }
            f93Var.f398889m = linkedList;
            ah0.v.J(null, new jm1.f(f93Var));
        }
    }

    public final ArrayList F3(List list, boolean z16) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = !z16 ? new ArrayList() : this.f357416p;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            br brVar = (br) it.next();
            a aVar = new a();
            aVar.f357319c = brVar;
            aVar.f357317a = 4;
            arrayList.add(aVar);
        }
        return arrayList;
    }
}
