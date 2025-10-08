package sm1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.br;
import wq4.r43;
import wq4.y50;

/* loaded from: classes4.dex */
public final class j0 extends k {

    /* renamed from: n, reason: collision with root package name */
    public int f357373n;

    /* renamed from: o, reason: collision with root package name */
    public r43 f357374o;

    /* renamed from: i, reason: collision with root package name */
    public final int f357371i = 10;

    /* renamed from: m, reason: collision with root package name */
    public final int f357372m = 5;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f357375p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f357376q = new ArrayList();

    public j0() {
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
        int size = this.f357373n;
        ArrayList arrayList = this.f357376q;
        ArrayList arrayList2 = this.f357375p;
        if (size <= 0) {
            size = arrayList2.size() > 0 ? arrayList2.size() + 0 : 0;
            if (arrayList.size() > 0) {
                size += arrayList.size();
            }
        }
        int i16 = this.f357371i;
        if (size < i16) {
            size = i16;
        }
        int i17 = size + this.f357372m;
        arrayList2.clear();
        arrayList.clear();
        lm1.c cVar = new lm1.c(0L, i17, 1);
        cVar.f66560i = true;
        ma5.g gVarJ = cVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new g0(this)).m(keeper);
    }

    @Override // sm1.k
    public void B3() {
        r43 r43Var;
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_CARD_COUPON_GIFT_LIST_STRING_SYNC, "");
        if (str == null || str.length() == 0) {
            r43Var = null;
        } else {
            r43Var = new r43();
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            try {
                r43Var.parseFrom(bytes);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (r43Var == null) {
            return;
        }
        this.f357378d.postValue(r43Var.f408727i);
        ArrayList arrayListF3 = F3(r43Var, false);
        this.f357373n = arrayListF3 != null ? arrayListF3.size() : 0;
        this.f357380f.postValue(arrayListF3);
    }

    @Override // sm1.k
    public void C3(a cardDataModel) {
        o0 o0Var;
        kotlin.jvm.internal.o.g(cardDataModel, "cardDataModel");
        br brVar = cardDataModel.f357319c;
        if (brVar != null) {
            m2.j("MicroMsg.CouponAndGiftCardViewModel", "do delete card: %s", brVar.f395851d);
            androidx.lifecycle.j0 j0Var = this.f357381g;
            o0 o0Var2 = (o0) j0Var.getValue();
            if (o0Var2 == o0.f357405f || o0Var2 == (o0Var = o0.f357406g)) {
                return;
            }
            this.f357382h.postValue(Boolean.TRUE);
            j0Var.postValue(o0Var);
            String user_card_id = brVar.f395851d;
            kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
            new lm1.a(user_card_id).j().s(new h0(this, o0Var2, cardDataModel));
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 3, 4);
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
        int i16 = this.f357373n;
        long j16 = 0;
        int i17 = this.f357371i;
        if (i16 > 0) {
            if (i16 >= i17) {
                i17 = i16;
            }
            i17 += i16;
        } else {
            r43 r43Var = this.f357374o;
            if (r43Var != null) {
                j16 = r43Var.f408725g;
            }
        }
        lm1.c cVar = new lm1.c(j16, i17, 1);
        cVar.f66560i = true;
        ma5.g gVarJ = cVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new i0(this)).m(keeper);
    }

    @Override // sm1.k
    public void E3() {
        r43 r43Var = this.f357374o;
        if (r43Var != null) {
            y50 y50Var = new y50();
            ArrayList arrayList = this.f357375p;
            if (!arrayList.isEmpty()) {
                Object objRemove = arrayList.remove(0);
                kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
                String str = ((a) objRemove).f357318b;
                if (str == null) {
                    str = "";
                }
                y50Var.f414936d = str;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    br brVar = ((a) it.next()).f357319c;
                    if (brVar != null) {
                        y50Var.f414937e.add(brVar);
                    }
                }
            }
            r43Var.f408728m = y50Var;
            y50 y50Var2 = new y50();
            ArrayList arrayList2 = this.f357376q;
            if (!arrayList2.isEmpty()) {
                Object objRemove2 = arrayList2.remove(0);
                kotlin.jvm.internal.o.f(objRemove2, "removeAt(...)");
                String str2 = ((a) objRemove2).f357318b;
                y50Var2.f414936d = str2 != null ? str2 : "";
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    br brVar2 = ((a) it5.next()).f357319c;
                    if (brVar2 != null) {
                        y50Var2.f414937e.add(brVar2);
                    }
                }
            }
            r43Var.f408729n = y50Var2;
            ah0.v.J(null, new jm1.a(r43Var));
        }
    }

    public final ArrayList F3(r43 r43Var, boolean z16) {
        if (r43Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = !z16 ? new ArrayList() : this.f357375p;
        ArrayList arrayList3 = !z16 ? new ArrayList() : this.f357376q;
        y50 y50Var = r43Var.f408728m;
        if (y50Var != null) {
            LinkedList items = y50Var.f414937e;
            kotlin.jvm.internal.o.f(items, "items");
            if (!items.isEmpty()) {
                if (arrayList2.isEmpty()) {
                    a aVar = new a();
                    aVar.f357317a = 0;
                    aVar.f357318b = y50Var.f414936d;
                    arrayList2.add(aVar);
                }
                Iterator it = items.iterator();
                while (it.hasNext()) {
                    br brVar = (br) it.next();
                    a aVar2 = new a();
                    aVar2.f357319c = brVar;
                    aVar2.f357317a = 2;
                    arrayList2.add(aVar2);
                }
            }
        }
        arrayList.addAll(arrayList2);
        y50 y50Var2 = r43Var.f408729n;
        if (y50Var2 != null) {
            LinkedList items2 = y50Var2.f414937e;
            kotlin.jvm.internal.o.f(items2, "items");
            if (!items2.isEmpty()) {
                if (arrayList3.isEmpty()) {
                    a aVar3 = new a();
                    aVar3.f357317a = 0;
                    aVar3.f357318b = y50Var2.f414936d;
                    arrayList3.add(aVar3);
                }
                Iterator it5 = items2.iterator();
                while (it5.hasNext()) {
                    br brVar2 = (br) it5.next();
                    a aVar4 = new a();
                    aVar4.f357319c = brVar2;
                    aVar4.f357317a = 1;
                    arrayList3.add(aVar4);
                }
            }
        }
        arrayList.addAll(arrayList3);
        return arrayList;
    }
}
