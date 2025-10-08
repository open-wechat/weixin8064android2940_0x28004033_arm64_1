package g32;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.r71;
import wq4.s31;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f235357d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(di5.p pVar) {
        super(1);
        this.f235357d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r71 r71Var;
        r71 r71Var2;
        Object next;
        Object next2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("errType=");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(" errCode=");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(", errMsg=");
        sb6.append(fVar != null ? fVar.f66522c : null);
        com.tencent.mm.sdk.platformtools.m2.e("CgiFinderGetNewLbsList", sb6.toString(), null);
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            LinkedList list = ((s31) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getResponse_list(...)");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((r71) next).getInteger(0) == 1) {
                    break;
                }
            }
            r71Var2 = (r71) next;
            LinkedList list2 = ((s31) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list2, "getResponse_list(...)");
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                r71 r71Var3 = (r71) next2;
                if (r71Var3.getInteger(0) == 2 || r71Var3.getInteger(0) == 3) {
                    break;
                }
            }
            r71Var = (r71) next2;
        } else {
            r71Var = null;
            r71Var2 = null;
        }
        di5.p pVar = this.f235357d;
        if (pVar == null) {
            return null;
        }
        pVar.invoke(r71Var2, r71Var);
        return oh5.f0.f319900a;
    }
}
