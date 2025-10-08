package cz4;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.SessionMsgSearchActionLogStruct;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.chatting.search.multi.FTSChattingConvMultiTabUI;
import com.tencent.mm.ui.chatting.search.multi.fragment.FTSMultiAllResultFragment;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f207141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f207142e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(k2 k2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f207141d = k2Var;
        this.f207142e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2(this.f207141d, this.f207142e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h2 h2Var = (h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        bz4.a aVar2 = bz4.a.f18829a;
        d05.u uVar = d05.u.f207372a;
        k2 k2Var = this.f207141d;
        int iE3 = ((z) uVar.c(k2Var.getActivity()).a(z.class)).E3();
        int iC3 = ((z) uVar.c(k2Var.getActivity()).a(z.class)).C3();
        String query = this.f207142e;
        kotlin.jvm.internal.o.g(query, "query");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiReporter", "report do search " + bz4.a.f18831c + ", " + bz4.a.f18834f + ", " + iE3 + ", " + iC3 + ' ' + query, null);
        aVar2.g(iE3);
        bz4.a.f18834f = query;
        bz4.a.f18842n = iC3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        bz4.a.f18836h = jCurrentTimeMillis;
        bz4.a.f18831c = String.valueOf(jCurrentTimeMillis);
        StringBuilder sb6 = new StringBuilder("setSearchSessionId >> ");
        sb6.append(bz4.a.f18831c);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiReporter", sb6.toString(), null);
        SessionMsgSearchActionLogStruct sessionMsgSearchActionLogStructA = aVar2.a();
        sessionMsgSearchActionLogStructA.f57368f = 4L;
        sessionMsgSearchActionLogStructA.f57371i = sessionMsgSearchActionLogStructA.b("query", query, true);
        sessionMsgSearchActionLogStructA.k();
        ((g2) uVar.c(k2Var.getActivity()).a(g2.class)).B3(8);
        ((v2) uVar.c(k2Var.getActivity()).a(v2.class)).G3(0);
        ((z) uVar.c(k2Var.getActivity()).a(z.class)).L3(query);
        v2 v2Var = (v2) uVar.c(k2Var.getActivity()).a(v2.class);
        v2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "updateQuery", null);
        Object obj2 = v2Var.f207258g.get(0);
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.search.multi.fragment.FTSMultiAllResultFragment");
        ((FTSMultiAllResultFragment) obj2).f190159r = true;
        v2Var.f207268t = 0;
        kotlinx.coroutines.q2 q2Var = v2Var.f207267s;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = v2Var.f207269u;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        z65.o0 o0Var = z65.o0.f442204d;
        if (v2Var.f207266r) {
            WeImageView weImageView = v2Var.f207263o;
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
            TextView textView = v2Var.f207262n;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        v2Var.f207271w = true;
        h0 h0Var = (h0) uVar.c(k2Var.getActivity()).a(h0.class);
        h0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "onSearch: ".concat(query), null);
        h0Var.C3();
        kotlinx.coroutines.q2 q2Var3 = h0Var.f207131u;
        if (q2Var3 != null) {
            kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
        }
        AppCompatActivity activity = h0Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.search.multi.FTSChattingConvMultiTabUI");
        for (UIComponent uIComponent : ((FTSChattingConvMultiTabUI) activity).getUiComponents()) {
            if (uIComponent instanceof a2) {
                a2 a2Var = (a2) uIComponent;
                yy4.k kVar = yy4.k.f440620e;
                a2Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j(a2Var.f207058d, "updateSearchState >> searchState " + kVar, null);
                a2Var.f207062h.postValue(kVar);
                kotlinx.coroutines.q2 q2Var4 = a2Var.f207065n;
                if (q2Var4 != null) {
                    kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
                }
            }
        }
        h0Var.f207120g.setValue(yy4.k.f440620e);
        if (h0Var.f207118e != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(h0Var.f207118e);
        }
        List list = h0Var.f207122i;
        kotlin.jvm.internal.o.e(list, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.fts.api.model.MatchInfo>");
        ((ArrayList) list).clear();
        h0Var.f207130t = false;
        h0Var.f207123m.clear();
        h0Var.f207124n.clear();
        h0Var.f207129s.clear();
        h0Var.f207128r.clear();
        az4.d dVar = h0Var.f207133w;
        dVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadMoreImageDataModel", "reset", null);
        dVar.f10494a = null;
        kotlinx.coroutines.q2 q2Var5 = dVar.f10496c;
        if (q2Var5 != null) {
            kotlinx.coroutines.o2.a(q2Var5, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var6 = h0Var.f207134x;
        if (q2Var6 != null) {
            kotlinx.coroutines.o2.a(q2Var6, null, 1, null);
        }
        h0Var.f207135y = false;
        h0Var.f207136z = false;
        h0Var.A = false;
        h0Var.B = false;
        h0Var.C = false;
        h0Var.D = false;
        h0Var.G.clear();
        AppCompatActivity activity2 = h0Var.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        d05.z zVar = d05.z.f207384a;
        ((v2) zVar.a(activity2).a(v2.class)).getClass();
        h0Var.f207119f = query;
        fs2.t tVar = new fs2.t();
        tVar.f233111c = query;
        tVar.f233112d = h0Var.f207117d;
        tVar.f233120l = hs2.e.f264702d;
        tVar.f233118j.add("create_talker_message\u200b");
        tVar.f233121m = h0Var;
        tVar.f233122n = new q3();
        tVar.f233110b = 3;
        h0Var.f207118e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(3, tVar);
        AppCompatActivity activity3 = h0Var.getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        if (((z) zVar.a(activity3).a(z.class)).f207298o) {
            AppCompatActivity activity4 = h0Var.getActivity();
            kotlin.jvm.internal.o.g(activity4, "activity");
            if (((z) zVar.a(activity4).a(z.class)).f207297n) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "getDataFromFlow >> " + query + ", " + h0Var.f207117d + ", " + h0Var.f207132v, null);
                if (!(query.length() == 0)) {
                    h0Var.f207134x = kotlinx.coroutines.l.d(h0Var.getMainScope(), null, null, new e0(h0Var, query, null), 3, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
