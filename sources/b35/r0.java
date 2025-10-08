package b35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r53.i3;

/* loaded from: classes.dex */
public final class r0 extends ob3.a {

    /* renamed from: d */
    public final oh5.g f11806d;

    /* renamed from: e */
    public final oh5.g f11807e;

    /* renamed from: f */
    public final ArrayList f11808f;

    /* renamed from: g */
    public final oh5.g f11809g;

    /* renamed from: h */
    public final oh5.g f11810h;

    /* renamed from: i */
    public final List f11811i;

    /* renamed from: m */
    public String f11812m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11806d = oh5.h.a(new e0(activity));
        this.f11807e = oh5.h.a(f0.f11729d);
        this.f11808f = new ArrayList();
        this.f11809g = oh5.h.a(new q0(this));
        this.f11810h = oh5.h.a(new d0(this));
        this.f11811i = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.tencent.mm.storage.o3] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [com.tencent.mm.contact.l, gl.b2] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    public static final List I3(r0 r0Var, int i16, boolean z16, fs2.u uVar) {
        Object obj;
        r0Var.getClass();
        List listI0 = uVar.f233130e;
        if (listI0 == null) {
            listI0 = ph5.p0.f327427d;
        }
        if (z16 && listI0.size() > 3) {
            listI0 = ph5.n0.I0(listI0, 3);
        }
        ArrayList arrayList = new ArrayList();
        i3 i3Var = (i3) rg0.j1.s(i3.class);
        Object[] objArr = null;
        o3 o3VarFa = i3Var != null ? ((u1) i3Var).fa() : null;
        Iterator it = listI0.iterator();
        int i17 = 0;
        ?? r102 = o3VarFa;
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
                    arrayList.add(cVar.a(r0Var.getActivity(), hVar.a(strH1, i18, i16), d3Var, i18, dVar));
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
            String str = wVar.f233145e;
            ?? r26 = str instanceof String ? str : objArr;
            if (r26 == 0) {
                m2.s("MicroMsg.SelectContactAddressBookSearchUIC", "Invalid auxIndex type: ".concat(str.getClass().getSimpleName()), objArr);
            } else {
                d3 d3VarN = r102 != 0 ? r102.n(r26, true) : objArr;
                if (d3VarN == 0) {
                    m2.s("MicroMsg.SelectContactAddressBookSearchUIC", "Contact not found for username: ".concat(r26), objArr);
                } else {
                    if (!d3VarN.v2()) {
                        obj = r102;
                        u25.d dVar2 = new u25.d(wVar, uVar.f233129d, i16, i17, 0, 0, null, z16, 112, null);
                        s25.h hVar2 = s25.j.G;
                        int i26 = s25.j.S;
                        String strH12 = d3VarN.h1();
                        kotlin.jvm.internal.o.f(strH12, "getUsername(...)");
                        s25.j jVarA = cVar.a(r0Var.getActivity(), hVar2.a(strH12, i26, i16), d3VarN, i26, dVar2);
                        if (i17 == 0 && z16) {
                            jVarA.f351536o = true;
                            StringBuilder sb6 = new StringBuilder("\"");
                            fs2.q qVar = uVar.f233129d;
                            String str2 = qVar != null ? qVar.f233099a : null;
                            if (str2 == null) {
                                str2 = "";
                            }
                            sb6.append(str2);
                            sb6.append('\"');
                            jVarA.m(sb6.toString());
                        }
                        arrayList.add(jVarA);
                    }
                    i17 = i19;
                    r102 = obj;
                    objArr = null;
                }
            }
            obj = r102;
            i17 = i19;
            r102 = obj;
            objArr = null;
        }
    }

    public static final hl.i1 J3(r0 r0Var) {
        return (hl.i1) ((oh5.n) r0Var.f11809g).getValue();
    }

    public final void K3() {
        m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "stopSearch", null);
        ArrayList arrayList = this.f11808f;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        G3(new g0(this));
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new h0(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ArrayList arrayList = this.f11808f;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }
}
