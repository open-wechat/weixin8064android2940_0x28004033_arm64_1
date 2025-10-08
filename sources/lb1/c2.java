package lb1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberManagerUI;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.vf6;
import wq4.wf6;

/* loaded from: classes8.dex */
public final class c2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneNumberManagerUI f297104d;

    public c2(PhoneNumberManagerUI phoneNumberManagerUI) {
        this.f297104d = phoneNumberManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        boolean z16;
        kotlin.jvm.internal.o.g(it, "it");
        h0 h0Var = this.f297104d.C;
        if (h0Var != null) {
            b2 b2Var = (b2) h0Var;
            if (b2Var.f297098f.size() >= 0) {
                Iterator it5 = b2Var.f297098f.iterator();
                while (it5.hasNext()) {
                    PhoneItem phoneItem = (PhoneItem) it5.next();
                    l2 l2Var = l2.f297218a;
                    j2 j2VarA = l2Var.a(b2Var.f297094b);
                    if (j2VarA != null) {
                        j2 j2VarA2 = l2Var.a(b2Var.f297094b);
                        Long lValueOf = j2VarA2 != null ? Long.valueOf(j2VarA2.f297189u) : null;
                        kotlin.jvm.internal.o.d(lValueOf);
                        j2VarA.f297189u = lValueOf.longValue() + 1;
                    }
                    String appId = b2Var.f297094b;
                    String mobile = phoneItem.f82302d;
                    kotlin.jvm.internal.o.g(appId, "appId");
                    kotlin.jvm.internal.o.g(mobile, "mobile");
                    a2 a2Var = new a2(b2Var);
                    vf6 vf6Var = new vf6();
                    vf6Var.f412471d = appId;
                    vf6Var.f412472e = mobile;
                    vf6Var.f412473f = 1;
                    ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/updateuserphone", appId, vf6Var, wf6.class).u(new r(a2Var))).p(new s(a2Var));
                }
            }
            o0 o0Var = o0.f297233a;
            ArrayList arrayList = b2Var.f297098f;
            kotlin.jvm.internal.o.d(arrayList);
            synchronized (o0Var) {
                ArrayList arrayList2 = (ArrayList) o0Var.b();
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    arrayList2.remove((PhoneItem) it6.next());
                }
                Iterator it7 = arrayList2.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        z16 = false;
                        break;
                    }
                    if (((PhoneItem) it7.next()).f82310o) {
                        z16 = true;
                        break;
                    }
                }
                if (!z16 && arrayList2.size() >= 1) {
                    ((PhoneItem) arrayList2.get(0)).f82310o = true;
                }
                o0Var.d(arrayList2);
            }
        }
        this.f297104d.L6(false);
        this.f297104d.M6();
        return true;
    }
}
