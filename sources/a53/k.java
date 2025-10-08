package a53;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import l43.t;
import ph5.b1;
import ph5.d0;
import qo4.w1;
import tw4.g4;
import tw4.t4;
import v80.q2;
import w80.g2;
import w80.n2;

/* loaded from: classes3.dex */
public abstract class k extends k43.k implements m, t4 {

    /* renamed from: d, reason: collision with root package name */
    public i1 f1241d;

    /* renamed from: e, reason: collision with root package name */
    public g2 f1242e;

    /* renamed from: f, reason: collision with root package name */
    public o f1243f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final void K3(k kVar, g4 g4Var, List list) throws Resources.NotFoundException {
        kVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            String string = kVar.getContext().getString(pVar.f1247b);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int i16 = pVar.f1248c;
            q qVar = pVar.f1246a;
            Integer num = pVar.f1249d;
            if (num != null) {
                g4Var.h(qVar.f1259d, string, i16, kVar.getContext().getResources().getColor(num.intValue()));
            } else {
                g4Var.h(qVar.f1259d, string, i16, 0);
            }
        }
    }

    @Override // a53.m
    public void E2(l43.k info, l43.p apiCenter, q type) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        kotlin.jvm.internal.o.g(type, "type");
        o oVarM3 = M3(info, apiCenter);
        this.f1243f = oVarM3;
        if (oVarM3 != null) {
            oVarM3.b(type);
        }
    }

    @Override // a53.m
    public void L(l43.k info, l43.p apiCenter) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        q43.e eVar = (q43.e) J3(q43.e.class);
        q43.j jVarI2 = eVar != null ? eVar.I2(info) : null;
        if (info.getType() == t.f295717e && jVarI2 == q43.j.f333075g) {
            n nVar = (n) J3(n.class);
            if (nVar != null) {
                x15.f fVar = (x15.f) nVar;
                i1 i1Var = new i1((Context) fVar.getActivity(), 0, true);
                i1Var.f198461i = new x15.e(fVar);
                x15.n nVar2 = new x15.n(fVar.getActivity(), info, apiCenter);
                i1Var.f198469q = nVar2;
                i1Var.f198453d = nVar2;
                i1Var.u();
                return;
            }
            return;
        }
        this.f1243f = M3(info, apiCenter);
        this.f1241d = new i1((Context) getActivity(), 0, true);
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) n0.c(w1.class))).getClass();
        com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
        i1 i1Var2 = this.f1241d;
        if (i1Var2 != null) {
            i1Var2.f198464n = new b(mVar, this);
        }
        if (i1Var2 != null) {
            i1Var2.f198479v = new c(mVar, this);
        }
        kotlin.jvm.internal.o.d(i1Var2);
        i1Var2.f198477u = new e(mVar, this);
        i1 i1Var3 = this.f1241d;
        if (i1Var3 != null) {
            i1Var3.f198461i = new f(this, info);
        }
        if (i1Var3 != null) {
            i1Var3.f198463m = new g(this, info);
        }
        if (i1Var3 != null) {
            i1Var3.f198465o = new h(this, info);
        }
        if (i1Var3 != null) {
            i1Var3.f198453d = new i(this);
        }
        if (i1Var3 != null) {
            i1Var3.A = new j(this);
        }
        if (i1Var3 != null) {
            i1Var3.f198469q = this;
        }
        if (i1Var3 != null) {
            i1Var3.f198475t = this;
        }
        if (i1Var3 != null) {
            i1Var3.f198481w = this;
        }
        if (i1Var3 != null) {
            i1Var3.u();
        }
        O3(info);
    }

    public abstract List L3(l43.k kVar);

    public o M3(l43.k info, l43.p apiCenter) {
        o aVar;
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        int iOrdinal = info.getType().ordinal();
        if (iOrdinal == 1) {
            aVar = new a(info, apiCenter);
        } else {
            if (iOrdinal != 2) {
                return null;
            }
            aVar = new l(info, apiCenter);
        }
        return aVar;
    }

    public abstract List N3(l43.k kVar);

    public void O3(l43.k info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        n2 n2Var = (n2) n0.c(n2.class);
        AppCompatActivity activity = getActivity();
        ((q2) n2Var).getClass();
        this.f1242e = new ScanCodeSheetItemLogic(activity);
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        o oVar;
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            wh5.a aVar = q.f1258p;
            int iC = b1.c(d0.q(aVar, 10));
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
            for (Object obj : aVar) {
                linkedHashMap.put(Integer.valueOf(((q) obj).f1259d), obj);
            }
            q qVar = (q) linkedHashMap.get(Integer.valueOf(itemId));
            if (qVar == null || (oVar = this.f1243f) == null) {
                return;
            }
            oVar.b(qVar);
        }
    }
}
