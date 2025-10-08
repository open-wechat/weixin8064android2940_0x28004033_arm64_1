package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a62;
import wq4.g21;
import wq4.v61;
import wq4.w61;
import wq4.z52;

/* loaded from: classes3.dex */
public final class mt extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f431289m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431289m = oh5.h.a(new lt(this, store));
    }

    public final wb2.i N3() {
        return (wb2.i) ((oh5.n) this.f431289m).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        vh0.p pVar;
        super.onLiveMsg(g21Var);
        ei0.v0 v0VarD3 = D3();
        boolean z16 = false;
        if (v0VarD3 != null && (pVar = v0VarD3.D) != null && pVar.i()) {
            z16 = true;
        }
        if (z16) {
            wb2.i iVarN3 = N3();
            Iterator it = iVarN3.f390324b.iterator();
            while (it.hasNext()) {
                wb2.g gVar = (wb2.g) it.next();
                long jA = qb2.ad.f334168a.a(((zd2.v0) ((kt) iVarN3.f390323a).b().a(zd2.v0.class)).f444185n);
                if (gVar.f390320b.getBoolean(4) && jA >= gVar.f390320b.getInteger(2) && gVar.g() && gVar.f()) {
                    gVar.k();
                }
            }
        }
        Iterator it5 = N3().f390324b.iterator();
        while (it5.hasNext()) {
            ((wb2.g) it5.next()).j(g21Var);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        z52 z52Var;
        LinkedList<a62> list;
        super.onLiveStart(v61Var);
        if (v61Var != null) {
            wb2.i iVarN3 = N3();
            iVarN3.getClass();
            w61 w61Var = (w61) v61Var.getCustom(85);
            if (w61Var != null && (z52Var = (z52) w61Var.getCustom(0)) != null && (list = z52Var.getList(0)) != null) {
                ArrayList arrayList = iVarN3.f390324b;
                arrayList.clear();
                StringBuilder sb6 = new StringBuilder("handleGuideInfoList: ");
                StringBuilder sb7 = new StringBuilder();
                for (a62 a62Var : list) {
                    sb7.append("[type: " + a62Var.getInteger(0) + " priority: " + a62Var.getInteger(1) + " watch_time: " + a62Var.getInteger(2) + " appearTime: " + a62Var.getInteger(3) + ", enablePreload: " + a62Var.getBoolean(4) + ']');
                    sb7.append("\n");
                }
                String string = sb7.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                sb6.append(string);
                com.tencent.mm.sdk.platformtools.m2.j("VisitorGuideManager", sb6.toString(), null);
                for (a62 a62Var2 : list) {
                    if (md2.j4.f304079a.E()) {
                        o32.g gVar = x52.nl.f420608z5;
                        if (((Number) gVar.p()).intValue() > 0) {
                            a62Var2.set(2, Integer.valueOf(((Number) gVar.p()).intValue()));
                        }
                        o32.g gVar2 = x52.nl.A5;
                        if (((Number) gVar2.p()).intValue() > 0) {
                            a62Var2.set(4, Boolean.valueOf(((Number) gVar2.p()).intValue() == 1));
                        }
                        o32.g gVar3 = x52.nl.B5;
                        if (((Number) gVar3.p()).intValue() > 1) {
                            a62Var2.set(3, Integer.valueOf(((Number) gVar3.p()).intValue()));
                        }
                    }
                    int integer = a62Var2.getInteger(0);
                    wb2.a aVar = iVarN3.f390323a;
                    if (integer == 1) {
                        arrayList.add(new wb2.b(aVar, a62Var2));
                    } else if (integer == 3) {
                        arrayList.add(new wb2.d(aVar, a62Var2));
                    } else if (integer == 4) {
                        arrayList.add(new wb2.j(aVar, a62Var2));
                    }
                }
            }
            Iterator it = N3().f390324b.iterator();
            while (it.hasNext()) {
                ((wb2.g) it.next()).h();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        Iterator it = N3().f390324b.iterator();
        while (it.hasNext()) {
            ((wb2.g) it.next()).h();
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        Iterator it = N3().f390324b.iterator();
        while (it.hasNext()) {
            ((wb2.g) it.next()).l();
        }
    }
}
