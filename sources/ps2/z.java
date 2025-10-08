package ps2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import nt0.kc;
import wq4.gk0;
import wq4.x46;

/* loaded from: classes9.dex */
public final class z implements at4.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f330570d;

    public z(b0 b0Var) {
        this.f330570d = b0Var;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        com.tencent.mm.protobuf.g gVar;
        tc0.c cVar;
        ft4.e eVar;
        LinearLayout linearLayoutA;
        os2.a state = (os2.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        b0 b0Var = this.f330570d;
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof tc0.k)) {
            tc0.k kVar = (tc0.k) dVar;
            ft4.e eVar2 = kVar.f233568a;
            if (eVar2 != null && (eVar2 instanceof tc0.l)) {
                b0Var.J3(kVar.f363476b, kVar.f363477c, kVar.f363478d, Boolean.valueOf(((tc0.l) eVar2).f363480a));
            }
            ft4.d dVar2 = state.f233567d;
            if (dVar2 != null && (dVar2 instanceof tc0.m)) {
                hl.w wVar = b0Var.f330518q;
                LinearLayout linearLayoutB = wVar != null ? wVar.b() : null;
                if (linearLayoutB != null) {
                    linearLayoutB.setVisibility(8);
                }
                hl.w wVar2 = b0Var.f330518q;
                if (wVar2 != null && (linearLayoutA = wVar2.a()) != null) {
                    linearLayoutA.removeAllViews();
                }
            }
        }
        b0 b0Var2 = this.f330570d;
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof tc0.c) && (eVar = (cVar = (tc0.c) dVar3).f233568a) != null && (eVar instanceof tc0.d)) {
            tc0.d dVar4 = (tc0.d) eVar;
            synchronized (b0Var2.f330519r) {
                if (kotlin.jvm.internal.o.b(b0Var2.f330509e, cVar.f363449b)) {
                    long j16 = b0Var2.f330510f;
                    long j17 = cVar.f363450c;
                    if (j16 == j17) {
                        boolean z16 = dVar4.f363458a;
                        LinkedList linkedList = cVar.f363452e;
                        b0Var2.f330511g = linkedList;
                        b0Var2.f330513i = cVar.f363455h;
                        String str = cVar.f363454g;
                        b0Var2.f330514m = str;
                        boolean z17 = cVar.f363457j;
                        b0Var2.f330517p = z17;
                        if (b0Var2.f330519r.f330559a && z16) {
                            b0.I3(b0Var2, cVar.f363449b, j17, linkedList, z16, str, cVar.f363456i, z17);
                        }
                    }
                }
            }
        }
        b0 b0Var3 = this.f330570d;
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof tc0.a)) {
            tc0.a aVar = (tc0.a) dVar5;
            b0Var3.f330516o = aVar.f363443f;
            if (kotlin.jvm.internal.o.b(aVar.f363439b, b0Var3.f330509e) && aVar.f363440c == b0Var3.f330510f) {
                if (b0Var3.f330511g.isEmpty()) {
                    b0.I3(b0Var3, aVar.f363439b, aVar.f363440c, new LinkedList(), aVar.f363441d, "", aVar.f363444g, b0Var3.f330517p);
                }
                synchronized (b0Var3.f330519r) {
                    m2.j(b0Var3.f330508d, "[fts][sug] footer received notifyLocalSearchEnd, hitLocal=" + aVar.f363441d, null);
                    if ((aVar.f363441d || aVar.f363442e) && (!b0Var3.f330511g.isEmpty())) {
                        b0.I3(b0Var3, aVar.f363439b, aVar.f363440c, b0Var3.f330511g, true, b0Var3.f330514m, aVar.f363444g, b0Var3.f330517p);
                    }
                    b0Var3.f330519r.f330559a = true;
                }
            }
        }
        b0 b0Var4 = this.f330570d;
        ft4.d dVar6 = state.f233567d;
        if (dVar6 != null && (dVar6 instanceof tc0.f)) {
            tc0.f fVar = (tc0.f) dVar6;
            gk0 gk0Var = fVar.f363464d;
            x46 x46Var = gk0Var.f399997d;
            if (!(x46Var != null && x46Var.f414013h == 3)) {
                int i16 = fVar.f363466f;
                b0Var4.K3(fVar.f363462b, gk0Var, i16 == 23 ? 7 : i16 == 29 ? 17 : 69, fVar.f363467g);
            } else if (x46Var != null && (gVar = x46Var.f414014i) != null) {
                String strI = gVar.i();
                String query = fVar.f363462b;
                b0Var4.getClass();
                kotlin.jvm.internal.o.g(query, "query");
                m2.j(b0Var4.f330508d, "[fts] startSearchItemDetailPageUrl query:" + query + " url:" + strI, null);
                if (kc.c() - b0Var4.f330512h > 1000) {
                    b0Var4.f330512h = kc.c();
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", strI);
                    intent.putExtra("key_init_url", strI);
                    intent.putExtra("key_search_query", query);
                    oq4.l.j(a3.f181960a, "webview", ".ui.tools.fts.MMSosWebViewUI", intent, null);
                }
            }
        }
        b0 b0Var5 = this.f330570d;
        ft4.d dVar7 = state.f233567d;
        if (dVar7 != null && (dVar7 instanceof tc0.g)) {
            tc0.g gVar2 = (tc0.g) dVar7;
            String str2 = gVar2.f363468b;
            long j18 = gVar2.f363469c;
            hl.w wVar3 = b0Var5.f330518q;
            if (wVar3 != null && wVar3.b().getVisibility() == 0) {
                LinkedList linkedList2 = new LinkedList();
                int iK = is4.a.k(b0Var5.getActivity());
                int childCount = wVar3.a().getChildCount();
                for (int i17 = 0; i17 < childCount; i17++) {
                    View childAt = wVar3.a().getChildAt(i17);
                    kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    int measuredHeight = childAt.getMeasuredHeight() + iArr[1];
                    Object tag = childAt.getTag();
                    kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FTSRelatedSugItem");
                    gk0 gk0Var2 = (gk0) tag;
                    if (1 <= measuredHeight && measuredHeight <= iK) {
                        linkedList2.add(gk0Var2);
                    }
                }
                BaseMvvmActivity baseMvvmActivityC3 = b0Var5.C3();
                if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
                    stateCenter2.v(new tc0.h(str2, j18, kc.c(), linkedList2));
                }
            }
        }
        b0 b0Var6 = this.f330570d;
        ft4.d dVar8 = state.f233567d;
        if (dVar8 == null || !(dVar8 instanceof tc0.b)) {
            return;
        }
        tc0.b bVar = (tc0.b) dVar8;
        if (kotlin.jvm.internal.o.b(bVar.f363445b, b0Var6.f330509e)) {
            gk0 gk0Var3 = new gk0();
            gk0Var3.f399999f = bVar.f363446c;
            gk0Var3.f399998e = 0;
            x46 x46Var2 = new x46();
            String str3 = b0Var6.f330509e;
            x46Var2.f414010e = str3;
            x46Var2.f414009d = str3;
            gk0Var3.f399997d = x46Var2;
            Activity context = b0Var6.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) context).a(ns2.g.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((ns2.g) c1VarA).f314035i = bVar.f363448e;
            BaseMvvmActivity baseMvvmActivityC32 = b0Var6.C3();
            if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
                return;
            }
            stateCenter.v(new tc0.f(b0Var6.f330509e, bVar.f363446c, -1, gk0Var3, 0, 29, bVar.f363447d, false, 128, null));
        }
    }
}
