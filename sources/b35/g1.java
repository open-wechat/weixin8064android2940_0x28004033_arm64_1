package b35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r53.i3;

/* loaded from: classes.dex */
public final class g1 extends ob3.a {

    /* renamed from: d */
    public final oh5.g f11734d;

    /* renamed from: e */
    public final oh5.g f11735e;

    /* renamed from: f */
    public final ArrayList f11736f;

    /* renamed from: g */
    public final oh5.g f11737g;

    /* renamed from: h */
    public final oh5.g f11738h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11734d = oh5.h.a(new v0(activity));
        this.f11735e = oh5.h.a(w0.f11827d);
        this.f11736f = new ArrayList();
        this.f11737g = oh5.h.a(new f1(this));
        this.f11738h = oh5.h.a(new u0(this));
    }

    public static final List I3(g1 g1Var, int i16, boolean z16, fs2.u uVar) {
        g1Var.getClass();
        List listSubList = (!z16 || uVar.f233130e.size() <= 3) ? uVar.f233130e : uVar.f233130e.subList(0, 3);
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.o.d(listSubList);
        Iterator it = listSubList.iterator();
        int i17 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            u25.c cVar = u25.d.f369206i;
            if (!zHasNext) {
                if (z16 && uVar.f233130e.size() > 3) {
                    d3 d3Var = new d3();
                    d3Var.c2(i16 + "_collapse");
                    u25.d dVar = new u25.d(null, null, i16, Integer.MAX_VALUE, 0, 0, null, z16, 115, null);
                    s25.h hVar = s25.j.G;
                    int i18 = s25.j.T;
                    String strH1 = d3Var.h1();
                    kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                    arrayList.add(cVar.a(g1Var.getActivity(), hVar.a(strH1, i18, i16), d3Var, i18, dVar));
                }
                return arrayList;
            }
            Object next = it.next();
            int i19 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            fs2.w wVar = (fs2.w) next;
            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(wVar.f233145e, true);
            if (!d3VarN.v2()) {
                u25.d dVar2 = new u25.d(wVar, uVar.f233129d, i16, i17, 0, 0, null, z16, 112, null);
                s25.h hVar2 = s25.j.G;
                int i26 = s25.j.S;
                String strH12 = d3VarN.h1();
                kotlin.jvm.internal.o.f(strH12, "getUsername(...)");
                s25.j jVarA = cVar.a(g1Var.getActivity(), hVar2.a(strH12, i26, i16), d3VarN, i26, dVar2);
                if (i17 == 0 && z16) {
                    jVarA.f351536o = true;
                    fs2.q qVar = uVar.f233129d;
                    String str = qVar != null ? qVar.f233099a : null;
                    if (str == null) {
                        str = "";
                    }
                    jVarA.f351537p = str;
                }
                arrayList.add(jVarA);
            }
            i17 = i19;
        }
    }

    public static final hl.i1 J3(g1 g1Var) {
        return (hl.i1) ((oh5.n) g1Var.f11737g).getValue();
    }

    public final void K3() {
        m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "stopSearch", null);
        ArrayList arrayList = this.f11736f;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        G3(new x0(this));
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new y0(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ArrayList arrayList = this.f11736f;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }
}
