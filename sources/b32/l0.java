package b32;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveIncomeUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import tw4.u7;
import wq4.ip1;
import wq4.y11;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f11571d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Context context) {
        super(1);
        this.f11571d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int size;
        ip1 ip1Var;
        LinkedList list;
        LinkedList list2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = fVar != null && fVar.f66520a == 0;
        Context context = this.f11571d;
        if (z16 && fVar.f66521b == 0) {
            StringBuilder sb6 = new StringBuilder("CgiFinderGetLiveIncomePage success: ");
            Object obj2 = (y11) fVar.f66523d;
            if (obj2 == null) {
                obj2 = "";
            }
            sb6.append(ah0.b0.g(obj2));
            m2.j("FinderRouterApi", sb6.toString(), null);
            y11 y11Var = (y11) fVar.f66523d;
            if (y11Var == null || (list2 = y11Var.getList(1)) == null) {
                size = 0;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    if (((ip1) obj3).getInteger(0) == 4) {
                        arrayList.add(obj3);
                    }
                }
                size = arrayList.size();
            }
            if (size <= 1) {
                y11 y11Var2 = (y11) fVar.f66523d;
                if (y11Var2 == null || (list = y11Var2.getList(1)) == null) {
                    ip1Var = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list) {
                        if (((ip1) obj4).getInteger(0) == 4) {
                            arrayList2.add(obj4);
                        }
                    }
                    ip1Var = (ip1) ph5.n0.X(arrayList2);
                }
                af4.i iVar = (af4.i) rg0.j1.s(af4.i.class);
                Context context2 = this.f11571d;
                Intent intent = new Intent();
                intent.putExtra("INCOME_RESP_DATA", ((y11) fVar.f66523d).initialProtobufBytes());
                int integer = ip1Var != null ? ip1Var.getInteger(1) : 1;
                y11 y11Var3 = (y11) fVar.f66523d;
                boolean z17 = y11Var3 != null ? y11Var3.getBoolean(3) : false;
                y11 y11Var4 = (y11) fVar.f66523d;
                ((df4.y) iVar).h(context2, intent, "", integer, z17, y11Var4 != null ? y11Var4.getString(2) : null);
            } else {
                Context context3 = this.f11571d;
                Intent intent2 = new Intent(context, (Class<?>) FinderLiveIncomeUI.class);
                intent2.putExtra("PARAMS_DATA", ((y11) fVar.f66523d).initialProtobufBytes());
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent2);
                Collections.reverse(arrayList3);
                ie0.a.d(context3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/api/FinderRouterApi$getIncomePageInfoAndEnterIncome$1", "invoke", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context3.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(context3, "com/tencent/mm/plugin/finder/api/FinderRouterApi$getIncomePageInfoAndEnterIncome$1", "invoke", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } else {
            m2.e("FinderRouterApi", "CgiFinderGetLiveIncomePage failed", null);
            u7.g(context, context.getString(R.string.cnc));
        }
        return oh5.f0.f319900a;
    }
}
