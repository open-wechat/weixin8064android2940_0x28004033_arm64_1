package y62;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.go1;
import wq4.hu1;
import wq4.ny2;
import wq4.zw2;

/* renamed from: y62.if */
/* loaded from: classes3.dex */
public final class Cif implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ jf f430907a;

    /* renamed from: b */
    public final /* synthetic */ String f430908b;

    /* renamed from: c */
    public final /* synthetic */ hu1 f430909c;

    public Cif(jf jfVar, String str, hu1 hu1Var) {
        this.f430907a = jfVar;
        this.f430908b = str;
        this.f430909c = hu1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        jf jfVar = this.f430907a;
        Object obj2 = null;
        com.tencent.mm.sdk.platformtools.m2.j(jfVar.f431012m, "CgiFinderLiveGetUserGameConfig errType=" + fVar.f66520a + " errCode=" + fVar.f66521b, null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            LinkedList list = ((go1) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getGame_user_info_list(...)");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ny2 ny2Var = (ny2) next;
                zw2 zw2Var = (zw2) ny2Var.getCustom(1);
                boolean z16 = false;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(zw2Var != null ? zw2Var.getString(0) : null)) {
                    zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
                    if (kotlin.jvm.internal.o.b(zw2Var2 != null ? zw2Var2.getString(0) : null, this.f430908b)) {
                        z16 = true;
                    }
                }
                if (z16) {
                    obj2 = next;
                    break;
                }
            }
            ny2 ny2Var2 = (ny2) obj2;
            jfVar.f431014o = ny2Var2;
            if (ny2Var2 != null) {
                jfVar.R3(this.f430909c);
                jfVar.Q3(jfVar.P3(ny2Var2));
            }
        }
        return oh5.f0.f319900a;
    }
}
