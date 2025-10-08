package pw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class c0 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ f0 f331262d;

    public c0(f0 f0Var) {
        this.f331262d = f0Var;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, ht4.u0 u0Var) {
        m2.j("GameLife.ConversationPresenter", "onGameLifeContactStorageChange eventId:[%d]", Integer.valueOf(u0Var.f264843b));
        if (u0Var.f264843b == 3) {
            Object obj = u0Var.f264845d;
            f0 f0Var = this.f331262d;
            f0Var.getClass();
            if (obj instanceof String) {
                if (((CharSequence) obj).length() > 0) {
                    LinkedList linkedList = f0Var.f331273b.f331296g;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : linkedList) {
                        iw2.i iVar = (iw2.i) obj2;
                        if (kotlin.jvm.internal.o.b(iVar.field_selfUserName, obj) || kotlin.jvm.internal.o.b(iVar.field_talker, obj)) {
                            arrayList.add(obj2);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        iw2.i iVar2 = (iw2.i) it.next();
                        m2.j("GameLife.ConversationPresenter", "[onContactStorageChange] username=" + obj, null);
                        zq4.f fVarA = zq4.e.a();
                        if (fVarA != null) {
                            x03.m0 m0Var = (x03.m0) fVarA;
                            m0Var.aa(iVar2.field_sessionId);
                            m0Var.aa(iVar2.field_selfUserName);
                        }
                        iw2.o.f274810a.a(iVar2, new w(f0Var));
                    }
                }
            }
        }
    }
}
