package sm1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.br;
import wq4.s90;

/* loaded from: classes4.dex */
public final class h0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ j0 f357352a;

    /* renamed from: b */
    public final /* synthetic */ o0 f357353b;

    /* renamed from: c */
    public final /* synthetic */ a f357354c;

    public h0(j0 j0Var, o0 o0Var, a aVar) {
        this.f357352a = j0Var;
        this.f357353b = o0Var;
        this.f357354c = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String ret_msg;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CouponAndGiftCardViewModel", "do delete card errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        j0 j0Var = this.f357352a;
        j0Var.f357382h.postValue(Boolean.FALSE);
        int i16 = fVar.f66520a;
        androidx.lifecycle.j0 j0Var2 = j0Var.f357381g;
        if (i16 == 0 && fVar.f66521b == 0) {
            s90 s90Var = (s90) fVar.f66523d;
            m2.j("MicroMsg.CouponAndGiftCardViewModel", "do delete card retCode: %s", Integer.valueOf(s90Var.f409707d));
            if (s90Var.f409707d == 0) {
                j0Var2.postValue(this.f357353b);
                androidx.lifecycle.j0 j0Var3 = j0Var.f357380f;
                ArrayList arrayList = (ArrayList) j0Var3.getValue();
                a aVar = this.f357354c;
                boolean zRemove = arrayList != null ? arrayList.remove(aVar) : false;
                StringBuilder sb6 = new StringBuilder("remove card, is removed: ");
                sb6.append(zRemove);
                sb6.append(", data type: ");
                sb6.append(aVar.f357317a);
                sb6.append(", errMsg: ");
                br brVar = aVar.f357319c;
                sb6.append(brVar != null ? brVar.f395851d : null);
                m2.j("MicroMsg.CouponAndGiftCardViewModel", sb6.toString(), null);
                if (zRemove) {
                    int i17 = aVar.f357317a;
                    if (i17 == 1) {
                        ArrayList arrayList2 = j0Var.f357376q;
                        arrayList2.remove(aVar);
                        if (arrayList2.size() == 1) {
                            Object objRemove = arrayList2.remove(0);
                            kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
                            a aVar2 = (a) objRemove;
                            if (arrayList != null) {
                                arrayList.remove(aVar2);
                            }
                        }
                    } else if (i17 == 2) {
                        ArrayList arrayList3 = j0Var.f357375p;
                        arrayList3.remove(aVar);
                        if (arrayList3.size() == 1) {
                            Object objRemove2 = arrayList3.remove(0);
                            kotlin.jvm.internal.o.f(objRemove2, "removeAt(...)");
                            a aVar3 = (a) objRemove2;
                            if (arrayList != null) {
                                arrayList.remove(aVar3);
                            }
                        }
                    }
                }
                j0Var3.postValue(arrayList);
                return oh5.f0.f319900a;
            }
            ret_msg = ((s90) fVar.f66523d).f409708e;
            kotlin.jvm.internal.o.f(ret_msg, "ret_msg");
        } else {
            ret_msg = "";
        }
        o0 o0Var = o0.f357409m;
        o0Var.f357411d = ret_msg;
        j0Var2.postValue(o0Var);
        return oh5.f0.f319900a;
    }
}
