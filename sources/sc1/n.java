package sc1;

import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.n37;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f354717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyManagePage f354718e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f354719f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w wVar, AppBrandPrivacyManagePage appBrandPrivacyManagePage, f0 f0Var) {
        super(1);
        this.f354717d = wVar;
        this.f354718e = appBrandPrivacyManagePage;
        this.f354719f = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        x appAuthScopeInfo = (x) obj;
        kotlin.jvm.internal.o.g(appAuthScopeInfo, "appAuthScopeInfo");
        w wVar = this.f354717d;
        wVar.getClass();
        String username = appAuthScopeInfo.f354736a;
        kotlin.jvm.internal.o.g(username, "username");
        HashMap map = wVar.f354735e;
        oh5.l lVar = (oh5.l) map.get(username);
        y yVar = lVar != null ? (y) lVar.f319907d : null;
        if (yVar != null) {
            List list = this.f354719f.f354682c;
            d dVar = AppBrandPrivacyManagePage.f84712e;
            AppBrandPrivacyManagePage appBrandPrivacyManagePage = this.f354718e;
            appBrandPrivacyManagePage.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : appAuthScopeInfo.f354737b) {
                if (list.contains(((o) obj2).f354720a.f405359d)) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                m2.s("MicroMsg.AppBrandPrivacyManagePage", "merge, not need", null);
            } else {
                LinkedList linkedList = new LinkedList(yVar.f354739b);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    o oVar = (o) it.next();
                    Iterator it5 = linkedList.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                        if (kotlin.jvm.internal.o.b(oVar.f354720a.f405359d, ((n37) next).f405359d)) {
                            break;
                        }
                    }
                    n37 n37Var = (n37) next;
                    if (oVar.f354721b) {
                        if (n37Var == null) {
                            n37 n37Var2 = new n37();
                            n37 n37Var3 = oVar.f354720a;
                            n37Var2.f405359d = n37Var3.f405359d;
                            n37Var2.f405360e = n37Var3.f405360e;
                            linkedList.addFirst(n37Var2);
                        }
                    } else if (n37Var != null) {
                        linkedList.remove(n37Var);
                    }
                }
                yVar = new y(yVar.f354738a, linkedList, yVar.f354740c);
            }
            y yVarO = appBrandPrivacyManagePage.O(yVar);
            String str = yVarO.f354738a.field_username;
            oh5.l lVar2 = (oh5.l) map.remove(str);
            if (lVar2 == null) {
                m2.s("MicroMsg.AppBrandPrivacyManagePage", "onUserAuthorizeScopeChanged, " + str + " is not exists", null);
            } else {
                int iIntValue = ((Number) lVar2.f319908e).intValue();
                m2.j("MicroMsg.AppBrandPrivacyManagePage", "onUserAuthorizeScopeChanged, pos: " + iIntValue, null);
                ArrayList arrayList2 = wVar.f354734d;
                arrayList2.remove(iIntValue);
                arrayList2.add(iIntValue, yVarO);
                kotlin.jvm.internal.o.d(str);
                map.put(str, new oh5.l(yVarO, Integer.valueOf(iIntValue)));
                wVar.notifyItemChanged(iIntValue);
            }
        }
        return oh5.f0.f319900a;
    }
}
