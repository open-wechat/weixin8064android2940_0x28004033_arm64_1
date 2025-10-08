package f73;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderVideoLoadMonitorStruct;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.ru;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView$onAttach$1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.j5;
import xm2.j7;

/* loaded from: classes14.dex */
public final class n extends UIComponent {

    /* renamed from: h */
    public static final j f226454h = new j(null);

    /* renamed from: d */
    public final oh5.g f226455d;

    /* renamed from: e */
    public final oh5.g f226456e;

    /* renamed from: f */
    public final oh5.g f226457f;

    /* renamed from: g */
    public a1 f226458g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f226455d = oh5.h.a(new m(this));
        this.f226456e = oh5.h.a(new k(this));
        this.f226457f = oh5.h.a(new l(this));
    }

    public final String B3() {
        if (!isBelongFragment()) {
            StringBuilder sb6 = new StringBuilder("comment:");
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            sb6.append(jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
            sb6.append(" contextId:");
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            sb6.append(jzVar2 != null ? jzVar2.f126832o : null);
            sb6.append(" activity:");
            sb6.append(getActivity());
            sb6.append(" this:");
            sb6.append(this);
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder("comment:");
        Activity context3 = getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        jz jzVar3 = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
        sb7.append(jzVar3 != null ? Integer.valueOf(jzVar3.f126830m) : null);
        sb7.append(" tabType:");
        Fragment fragment = getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        sb7.append(finderHomeTabFragment != null ? Integer.valueOf(finderHomeTabFragment.f121580p) : null);
        sb7.append(" contextId:");
        Activity context4 = getContext();
        kotlin.jvm.internal.o.g(context4, "context");
        jz jzVar4 = context4 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context4).a(jz.class) : null;
        sb7.append(jzVar4 != null ? jzVar4.f126832o : null);
        sb7.append(" fragment:");
        sb7.append(getFragment());
        return sb7.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C3(DataBuffer data, int i16, j7 videoCore, h42.c cVar, int i17) {
        String str;
        fk2.o0 o0VarR3;
        fn2.m0 m0Var;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(videoCore, "videoCore");
        StringBuilder sb6 = new StringBuilder("onAttach ");
        sb6.append(B3());
        sb6.append(" isEnableMonitorView:");
        j jVar = f226454h;
        sb6.append(jVar.a());
        sb6.append(" isEnableVideoLoadStrategyMonitor:");
        sb6.append(jVar.b());
        sb6.append("  ");
        m2.j("FinderStreamMonitorUIC", sb6.toString(), null);
        if (jVar.a()) {
            View view = (View) ((oh5.n) this.f226455d).getValue();
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).addView(ad.b(getContext()).inflate(R.layout.afy, this instanceof ViewGroup ? (ViewGroup) this : null, false));
            FinderStreamMonitorView finderStreamMonitorView = (FinderStreamMonitorView) ((oh5.n) this.f226457f).getValue();
            if (finderStreamMonitorView != null) {
                finderStreamMonitorView.f140666o = true;
                finderStreamMonitorView.f140662h = data;
                finderStreamMonitorView.f140667p = i17;
                finderStreamMonitorView.f140663i = videoCore;
                RecyclerView recyclerView = finderStreamMonitorView.getRecyclerView();
                FinderStreamMonitorView$onAttach$1 finderStreamMonitorView$onAttach$1 = new FinderStreamMonitorView$onAttach$1(finderStreamMonitorView.getContext());
                finderStreamMonitorView$onAttach$1.setItemPrefetchEnabled(false);
                recyclerView.setLayoutManager(finderStreamMonitorView$onAttach$1);
                t tVar = new t(finderStreamMonitorView);
                tVar.setHasStableIds(true);
                finderStreamMonitorView.getRecyclerView().setAdapter(tVar);
                finderStreamMonitorView.getRecyclerView().setHasFixedSize(true);
                if (cVar != null) {
                    cVar.a(finderStreamMonitorView.A);
                }
                finderStreamMonitorView.getRecyclerView().setNestedScrollingEnabled(false);
                finderStreamMonitorView.getRecyclerView().setOnTouchListener(new l0(finderStreamMonitorView));
                ((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ga().d(finderStreamMonitorView.f140672u);
                ru ruVar = yx.E1;
                w callback = finderStreamMonitorView.f140671t;
                kotlin.jvm.internal.o.g(callback, "callback");
                yx.G1.add(callback);
            }
            View view2 = (View) ((oh5.n) this.f226456e).getValue();
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorUIC", "onAttach", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;ILcom/tencent/mm/plugin/finder/video/FinderVideoCore;Lcom/tencent/mm/plugin/finder/event/base/EventDispatcher;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/monitor/FinderStreamMonitorUIC", "onAttach", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;ILcom/tencent/mm/plugin/finder/video/FinderVideoCore;Lcom/tencent/mm/plugin/finder/event/base/EventDispatcher;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            D3(nk.h(getContext()));
        }
        if (jVar.b()) {
            a1 a1Var = new a1();
            this.f226458g = a1Var;
            Activity context = getContext();
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            if (jzVar == null || (str = jzVar.f126832o) == null) {
                str = "";
            }
            Activity context3 = getContext();
            kotlin.jvm.internal.o.g(context3, "context");
            jz jzVar2 = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
            int i18 = jzVar2 != null ? jzVar2.f126830m : 0;
            kotlin.jvm.internal.o.g(context, "context");
            m2.j("FinderStreamVideoLoadStrategyMonitor", "attach " + i18 + " tabType:" + i17 + ' ' + str + ' ' + a1Var, null);
            a1Var.f226348c = data;
            a1Var.f226349d = str;
            a1Var.f226350e = i18;
            a1Var.f226351f = i17;
            a1Var.f226347b = cVar;
            if (cVar != null) {
                cVar.a(a1Var.f226359n);
            }
            ((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ga().d(a1Var.f226360o);
            ru ruVar2 = yx.E1;
            w0 callback2 = a1Var.f226357l;
            kotlin.jvm.internal.o.g(callback2, "callback");
            yx.G1.add(callback2);
            ConcurrentHashMap concurrentHashMap = a1Var.f226352g;
            a1Var.i("attach", data, concurrentHashMap);
            o1 o1Var = a1Var.f226346a;
            o1Var.getClass();
            m2.j("StrategyAsyncMonitor", "attach", null);
            o1Var.f226478d = context;
            o1Var.f226480f = data;
            o1Var.f226482h = concurrentHashMap;
            o1Var.f226481g = videoCore;
            o1Var.f226479e = ((w6) bv4.n0.c(w6.class)).Qd();
            o1Var.e();
            a1Var.f226358m.alive();
            Activity context4 = getContext();
            kotlin.jvm.internal.o.g(context4, "context");
            jz jzVar3 = context4 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context4).a(jz.class) : null;
            if (jzVar3 == null || (o0VarR3 = jzVar3.R3(i17)) == null || (m0Var = o0VarR3.f230522o) == null) {
                return;
            }
            m0Var.f232151i = this.f226458g;
        }
    }

    public final void D3(int i16) {
        oh5.g gVar = this.f226457f;
        FinderStreamMonitorView finderStreamMonitorView = (FinderStreamMonitorView) ((oh5.n) gVar).getValue();
        ViewGroup.LayoutParams layoutParams = finderStreamMonitorView != null ? finderStreamMonitorView.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = i16;
        }
        FinderStreamMonitorView finderStreamMonitorView2 = (FinderStreamMonitorView) ((oh5.n) gVar).getValue();
        if (finderStreamMonitorView2 != null) {
            finderStreamMonitorView2.requestLayout();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        m2.j("FinderStreamMonitorUIC", "onCreate " + B3(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws JSONException {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        ConcurrentHashMap concurrentHashMap;
        b1 b1Var;
        CopyOnWriteArrayList copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        CancellationException cancellationException = null;
        m2.j("FinderStreamMonitorUIC", "onDestroy " + B3(), null);
        a1 a1Var = this.f226458g;
        if (a1Var != null) {
            h42.c cVar = a1Var.f226347b;
            if (cVar != null) {
                cVar.d(a1Var.f226359n);
            }
            s64.r rVarGa = ((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ga();
            rVarGa.getClass();
            x0 callback = a1Var.f226360o;
            kotlin.jvm.internal.o.g(callback, "callback");
            rVarGa.f352327e.remove(callback);
            ru ruVar = yx.E1;
            w0 callback2 = a1Var.f226357l;
            kotlin.jvm.internal.o.g(callback2, "callback");
            yx.G1.remove(callback2);
            DataBuffer dataBuffer = a1Var.f226348c;
            if (dataBuffer == null) {
                kotlin.jvm.internal.o.o(oa.b.SOURCE);
                throw null;
            }
            int size = dataBuffer.size();
            ConcurrentHashMap concurrentHashMap2 = a1Var.f226352g;
            String str = " \n";
            if (size <= 0) {
                concurrentHashMap = concurrentHashMap2;
            } else {
                DataBuffer dataBuffer2 = a1Var.f226348c;
                if (dataBuffer2 == null) {
                    kotlin.jvm.internal.o.o(oa.b.SOURCE);
                    throw null;
                }
                int size2 = dataBuffer2.size();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                    if (((p0) entry.getValue()).f226491a.h() == 4) {
                        linkedHashMap3.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
                    if (((p0) entry2.getValue()).f226491a.h() == 9) {
                        linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                    }
                }
                int size3 = linkedHashMap4.size();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                for (Map.Entry entry3 : concurrentHashMap2.entrySet()) {
                    if (((p0) entry3.getValue()).f226491a.h() == 2) {
                        linkedHashMap5.put(entry3.getKey(), entry3.getValue());
                    }
                }
                int size4 = linkedHashMap5.size();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                for (Map.Entry entry4 : concurrentHashMap2.entrySet()) {
                    if (((p0) entry4.getValue()).f226495e) {
                        linkedHashMap6.put(entry4.getKey(), entry4.getValue());
                    }
                }
                int size5 = linkedHashMap6.size();
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                for (Map.Entry entry5 : concurrentHashMap2.entrySet()) {
                    if (((p0) entry5.getValue()).f226496f) {
                        linkedHashMap7.put(entry5.getKey(), entry5.getValue());
                    }
                }
                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                for (Map.Entry entry6 : concurrentHashMap2.entrySet()) {
                    if (((p0) entry6.getValue()).f226496f && ((p0) entry6.getValue()).f226497g.f226552a) {
                        linkedHashMap8.put(entry6.getKey(), entry6.getValue());
                    }
                }
                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                for (Map.Entry entry7 : concurrentHashMap2.entrySet()) {
                    if (((p0) entry7.getValue()).f226496f && ((p0) entry7.getValue()).f226498h.f226552a) {
                        linkedHashMap9.put(entry7.getKey(), entry7.getValue());
                    }
                }
                LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                for (Map.Entry entry8 : concurrentHashMap2.entrySet()) {
                    if (((p0) entry8.getValue()).f226496f && ((p0) entry8.getValue()).f226499i.f226552a) {
                        linkedHashMap10.put(entry8.getKey(), entry8.getValue());
                    }
                }
                DataBuffer dataBuffer3 = a1Var.f226348c;
                if (dataBuffer3 == null) {
                    kotlin.jvm.internal.o.o(oa.b.SOURCE);
                    throw null;
                }
                String str2 = "FinderStreamVideoLoadStrategyMonitor";
                if (dataBuffer3.size() != concurrentHashMap2.size()) {
                    StringBuilder sb6 = new StringBuilder("evaluateStreamQos diff:[");
                    DataBuffer dataBuffer4 = a1Var.f226348c;
                    if (dataBuffer4 == null) {
                        kotlin.jvm.internal.o.o(oa.b.SOURCE);
                        throw null;
                    }
                    sb6.append(dataBuffer4.size());
                    sb6.append(" -- ");
                    sb6.append(concurrentHashMap2.size());
                    sb6.append("] \nsource:");
                    DataBuffer dataBuffer5 = a1Var.f226348c;
                    if (dataBuffer5 == null) {
                        kotlin.jvm.internal.o.o(oa.b.SOURCE);
                        throw null;
                    }
                    linkedHashMap = linkedHashMap9;
                    linkedHashMap2 = linkedHashMap10;
                    ArrayList arrayList = new ArrayList(ph5.d0.q(dataBuffer5, 10));
                    Iterator<T> it = dataBuffer5.iterator();
                    while (it.hasNext()) {
                        arrayList.add(ah0.v.t(((j5) it.next()).getItemId()));
                    }
                    sb6.append(ph5.n0.e0(arrayList, " ", null, null, 0, null, null, 62, null));
                    sb6.append("  \nxxlife:");
                    ArrayList arrayList2 = new ArrayList(concurrentHashMap2.size());
                    Iterator it5 = concurrentHashMap2.entrySet().iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(ah0.v.t(((p0) ((Map.Entry) it5.next()).getValue()).f226491a.getItemId()));
                    }
                    sb6.append(ph5.n0.e0(arrayList2, " ", null, null, 0, null, null, 62, null));
                    sb6.append(" \n");
                    m2.s("FinderStreamVideoLoadStrategyMonitor", sb6.toString(), null);
                } else {
                    linkedHashMap = linkedHashMap9;
                    linkedHashMap2 = linkedHashMap10;
                }
                String str3 = "evaluateStreamQos: \n\u573a\u666f\uff1a" + a1Var.f226350e + " Tab:" + a1Var.f226351f + " \n\u603b\u62c9\u53d6:" + size2 + " \u89c6\u9891:" + linkedHashMap3.size() + " \u76f4\u64ad:" + size3 + " \u56fe\u7247:" + size4 + " \n\u66dd\u5149\uff1a" + size5 + " \u89c6\u9891\u8d77\u64ad\uff1a" + linkedHashMap7.size() + " \n\u4e00\u6bb5\u9884\u52a0\u8f7d\u547d\u4e2d\u7387\uff1a" + a1Var.b(linkedHashMap8.size(), linkedHashMap7.size()) + " \n\u4e8c\u6bb5\u9884\u52a0\u8f7d\u547d\u4e2d\u7387\uff1a" + a1Var.b(linkedHashMap.size(), linkedHashMap7.size()) + " \n\u9884\u6e32\u67d3\u547d\u4e2d\u7387\uff1a   " + a1Var.b(linkedHashMap2.size(), linkedHashMap7.size()) + " \n";
                Map mapC = a1Var.c(linkedHashMap7, linkedHashMap8);
                LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) mapC;
                for (Map.Entry entry9 : concurrentHashMap3.entrySet()) {
                    if (((p0) entry9.getValue()).f226497g.f226554c == 1) {
                        linkedHashMap11.put(entry9.getKey(), entry9.getValue());
                    }
                }
                LinkedHashMap linkedHashMap12 = new LinkedHashMap();
                for (Map.Entry entry10 : concurrentHashMap3.entrySet()) {
                    if (((p0) entry10.getValue()).f226497g.f226554c == 2) {
                        linkedHashMap12.put(entry10.getKey(), entry10.getValue());
                    }
                }
                LinkedHashMap linkedHashMap13 = new LinkedHashMap();
                for (Map.Entry entry11 : concurrentHashMap3.entrySet()) {
                    if (((p0) entry11.getValue()).f226497g.f226554c == 4) {
                        linkedHashMap13.put(entry11.getKey(), entry11.getValue());
                    }
                }
                LinkedHashMap linkedHashMap14 = new LinkedHashMap();
                for (Map.Entry entry12 : concurrentHashMap3.entrySet()) {
                    if (((p0) entry12.getValue()).f226497g.f226554c == 5) {
                        linkedHashMap14.put(entry12.getKey(), entry12.getValue());
                    }
                }
                String str4 = "stageOne failCount:" + concurrentHashMap3.size() + " \n" + a1Var.h("\u6587\u4ef6\u52a0\u8f7d\u5b8c\u6bd5", linkedHashMap11, mapC) + a1Var.h("\u9884\u52a0\u8f7d\u672a\u5b8c\u6210", linkedHashMap12, mapC) + a1Var.h("\u843d\u5730\u4e0d\u8db35s", linkedHashMap13, mapC) + a1Var.h("\u51b7\u542f\u52a8", linkedHashMap14, mapC) + a1Var.h("\u672a\u77e5\u539f\u56e0", a1Var.c(a1Var.c(a1Var.c(a1Var.c(mapC, linkedHashMap11), linkedHashMap12), linkedHashMap13), linkedHashMap14), mapC) + '\n';
                Map mapC2 = a1Var.c(linkedHashMap7, linkedHashMap);
                LinkedHashMap linkedHashMap15 = new LinkedHashMap();
                ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) mapC2;
                for (Map.Entry entry13 : concurrentHashMap4.entrySet()) {
                    ConcurrentHashMap concurrentHashMap5 = concurrentHashMap2;
                    if (((p0) entry13.getValue()).f226498h.f226554c == 1) {
                        linkedHashMap15.put(entry13.getKey(), entry13.getValue());
                    }
                    concurrentHashMap2 = concurrentHashMap5;
                }
                concurrentHashMap = concurrentHashMap2;
                LinkedHashMap linkedHashMap16 = new LinkedHashMap();
                Iterator it6 = concurrentHashMap4.entrySet().iterator();
                while (it6.hasNext()) {
                    Map.Entry entry14 = (Map.Entry) it6.next();
                    Iterator it7 = it6;
                    String str5 = str2;
                    if (((p0) entry14.getValue()).f226498h.f226554c == 2) {
                        linkedHashMap16.put(entry14.getKey(), entry14.getValue());
                    }
                    str2 = str5;
                    it6 = it7;
                }
                String str6 = str2;
                LinkedHashMap linkedHashMap17 = new LinkedHashMap();
                Iterator it8 = concurrentHashMap4.entrySet().iterator();
                while (it8.hasNext()) {
                    Map.Entry entry15 = (Map.Entry) it8.next();
                    Iterator it9 = it8;
                    String str7 = str4;
                    if (((p0) entry15.getValue()).f226498h.f226554c == 4) {
                        linkedHashMap17.put(entry15.getKey(), entry15.getValue());
                    }
                    str4 = str7;
                    it8 = it9;
                }
                String str8 = str4;
                LinkedHashMap linkedHashMap18 = new LinkedHashMap();
                Iterator it10 = concurrentHashMap4.entrySet().iterator();
                while (it10.hasNext()) {
                    Map.Entry entry16 = (Map.Entry) it10.next();
                    Iterator it11 = it10;
                    String str9 = str3;
                    if (((p0) entry16.getValue()).f226498h.f226554c == 5) {
                        linkedHashMap18.put(entry16.getKey(), entry16.getValue());
                    }
                    str3 = str9;
                    it10 = it11;
                }
                String str10 = str3;
                String str11 = "stageTwo failCount:" + concurrentHashMap4.size() + " \n" + a1Var.h("\u6587\u4ef6\u52a0\u8f7d\u5b8c\u6bd5", linkedHashMap15, mapC2) + a1Var.h("\u9884\u52a0\u8f7d\u672a\u5b8c\u6210", linkedHashMap16, mapC2) + a1Var.h("\u843d\u5730\u4e0d\u8db35s", linkedHashMap17, mapC2) + a1Var.h("\u51b7\u542f\u52a8", linkedHashMap18, mapC2) + a1Var.h("\u672a\u77e5\u539f\u56e0", a1Var.c(a1Var.c(a1Var.c(a1Var.c(mapC2, linkedHashMap15), linkedHashMap16), linkedHashMap17), linkedHashMap18), mapC2) + '\n';
                Map mapC3 = a1Var.c(linkedHashMap7, linkedHashMap2);
                LinkedHashMap linkedHashMap19 = new LinkedHashMap();
                ConcurrentHashMap concurrentHashMap6 = (ConcurrentHashMap) mapC3;
                for (Map.Entry entry17 : concurrentHashMap6.entrySet()) {
                    if (((p0) entry17.getValue()).f226499i.f226554c == 3) {
                        linkedHashMap19.put(entry17.getKey(), entry17.getValue());
                    }
                }
                LinkedHashMap linkedHashMap20 = new LinkedHashMap();
                for (Map.Entry entry18 : concurrentHashMap6.entrySet()) {
                    if (((p0) entry18.getValue()).f226499i.f226554c == 4) {
                        linkedHashMap20.put(entry18.getKey(), entry18.getValue());
                    }
                }
                String str12 = "stagePreRender failCount:" + concurrentHashMap6.size() + " \n" + a1Var.h("\u65e0\u9884\u52a0\u8f7d", linkedHashMap19, mapC3) + a1Var.h("\u843d\u5730\u4e0d\u8db35s", linkedHashMap20, mapC3) + a1Var.h("\u672a\u77e5\u539f\u56e0", a1Var.c(a1Var.c(mapC3, linkedHashMap19), linkedHashMap20), mapC3) + '\n';
                LinkedHashMap linkedHashMap21 = new LinkedHashMap();
                for (Map.Entry entry19 : linkedHashMap7.entrySet()) {
                    if (((p0) entry19.getValue()).f226494d.f226523b <= 0) {
                        linkedHashMap21.put(entry19.getKey(), entry19.getValue());
                    }
                }
                cancellationException = null;
                m2.e(str6, str10 + ' ' + str8 + ' ' + str11 + ' ' + str12 + ' ' + ("invalidReport failCount:" + linkedHashMap21.size() + " \n" + a1Var.h("\u4e0a\u62a5\u5f02\u5e38", linkedHashMap21, linkedHashMap7) + '\n'), null);
            }
            o1 o1Var = a1Var.f226346a;
            o1Var.f();
            kotlinx.coroutines.y0.e(o1Var.f226475a, cancellationException, 1, cancellationException);
            CopyOnWriteArrayList copyOnWriteArrayList3 = o1Var.f226485k;
            CopyOnWriteArrayList copyOnWriteArrayList4 = o1Var.f226484j;
            Iterator it12 = copyOnWriteArrayList3.iterator();
            while (true) {
                boolean zHasNext = it12.hasNext();
                b1Var = o1Var.f226486l;
                if (!zHasNext) {
                    break;
                }
                k1 k1Var = (k1) it12.next();
                o1 o1Var2 = o1Var;
                l1 l1Var = k1Var.f226442a;
                Iterator it13 = it12;
                l1 l1Var2 = l1.f226448d;
                a1 a1Var2 = a1Var;
                String str13 = k1Var.f226445d;
                String str14 = str;
                p0 p0Var = k1Var.f226443b;
                if (l1Var == l1Var2) {
                    b1Var.getClass();
                    FinderVideoLoadMonitorStruct finderVideoLoadMonitorStruct = new FinderVideoLoadMonitorStruct();
                    copyOnWriteArrayList = copyOnWriteArrayList3;
                    copyOnWriteArrayList2 = copyOnWriteArrayList4;
                    b1Var.a(101L, p0Var, finderVideoLoadMonitorStruct);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("hit", 1);
                    jSONObject.put("reasonType", -1);
                    jSONObject.put("reasonStr", str13);
                    jSONObject.put("count", k1Var.f226444c + 1);
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    finderVideoLoadMonitorStruct.f55171p = finderVideoLoadMonitorStruct.b("aSyncStage1PreloadFail", wk5.i0.r(string, ",", ";", false), true);
                    finderVideoLoadMonitorStruct.l();
                } else {
                    copyOnWriteArrayList = copyOnWriteArrayList3;
                    copyOnWriteArrayList2 = copyOnWriteArrayList4;
                    if (l1Var == l1.f226449e) {
                        b1Var.getClass();
                        FinderVideoLoadMonitorStruct finderVideoLoadMonitorStruct2 = new FinderVideoLoadMonitorStruct();
                        b1Var.a(102L, p0Var, finderVideoLoadMonitorStruct2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("hit", true);
                        jSONObject2.put("reasonType", -1);
                        jSONObject2.put("reasonStr", str13);
                        jSONObject2.put("count", k1Var.f226444c + 1);
                        String string2 = jSONObject2.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        finderVideoLoadMonitorStruct2.f55172q = finderVideoLoadMonitorStruct2.b("aSyncStage2PreloadFail", wk5.i0.r(string2, ",", ";", false), true);
                        finderVideoLoadMonitorStruct2.l();
                    }
                }
                copyOnWriteArrayList3 = copyOnWriteArrayList;
                o1Var = o1Var2;
                it12 = it13;
                a1Var = a1Var2;
                str = str14;
                copyOnWriteArrayList4 = copyOnWriteArrayList2;
            }
            a1 a1Var3 = a1Var;
            CopyOnWriteArrayList copyOnWriteArrayList5 = copyOnWriteArrayList3;
            CopyOnWriteArrayList copyOnWriteArrayList6 = copyOnWriteArrayList4;
            String str15 = str;
            Iterator it14 = copyOnWriteArrayList6.iterator();
            while (it14.hasNext()) {
                j1 j1Var = (j1) it14.next();
                kotlin.jvm.internal.o.d(j1Var);
                b1Var.getClass();
                FinderVideoLoadMonitorStruct finderVideoLoadMonitorStruct3 = new FinderVideoLoadMonitorStruct();
                b1Var.a(104L, j1Var.f226438a, finderVideoLoadMonitorStruct3);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("hit", true);
                jSONObject3.put("reasonType", -1);
                jSONObject3.put("reasonStr", "");
                jSONObject3.put("count", j1Var.f226439b + 1);
                String string3 = jSONObject3.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                finderVideoLoadMonitorStruct3.f55172q = finderVideoLoadMonitorStruct3.b("aSyncStage2PreloadFail", wk5.i0.r(string3, ",", ";", false), true);
                finderVideoLoadMonitorStruct3.l();
                copyOnWriteArrayList5 = copyOnWriteArrayList5;
            }
            CopyOnWriteArrayList copyOnWriteArrayList7 = copyOnWriteArrayList5;
            StringBuilder sb7 = new StringBuilder("evaluate \n\u9884\u52a0\u8f7d\u5f02\u5e38feed:");
            sb7.append(copyOnWriteArrayList7.size());
            sb7.append(" Count:");
            sb7.append(copyOnWriteArrayList7.size());
            sb7.append(" list:");
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(copyOnWriteArrayList7, 10));
            Iterator it15 = copyOnWriteArrayList7.iterator();
            while (it15.hasNext()) {
                k1 k1Var2 = (k1) it15.next();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(k1Var2.f226443b.f226492b);
                sb8.append('.');
                sb8.append(k1Var2.f226442a);
                arrayList3.add(sb8.toString());
            }
            sb7.append(ph5.n0.e0(arrayList3, " ", null, null, 0, null, null, 62, null));
            sb7.append(" \n\u64ad\u653e\u5f02\u5e38feed:");
            sb7.append(copyOnWriteArrayList6.size());
            sb7.append(" Count:");
            sb7.append(copyOnWriteArrayList6.size());
            sb7.append(" list:");
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(copyOnWriteArrayList6, 10));
            Iterator it16 = copyOnWriteArrayList6.iterator();
            while (it16.hasNext()) {
                arrayList4.add(String.valueOf(((j1) it16.next()).f226438a.f226492b));
            }
            sb7.append(ph5.n0.e0(arrayList4, " ", null, null, 0, null, null, 62, null));
            sb7.append(str15);
            m2.e("StrategyAsyncMonitor", String.valueOf(sb7.toString()), null);
            copyOnWriteArrayList7.clear();
            copyOnWriteArrayList6.clear();
            a1Var3.f226358m.dead();
            concurrentHashMap.clear();
            a1Var3.f226353h.clear();
            a1Var3.f226354i.clear();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        a1 a1Var = this.f226458g;
        if (a1Var != null) {
            a1Var.f226346a.f();
        }
        m2.j("FinderStreamMonitorUIC", "onPause " + B3(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        a1 a1Var = this.f226458g;
        if (a1Var != null) {
            a1Var.f226346a.e();
        }
        m2.j("FinderStreamMonitorUIC", "onResume " + B3(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        a1 a1Var = this.f226458g;
        if (a1Var != null) {
            a1Var.f226346a.e();
        }
        m2.j("FinderStreamMonitorUIC", "onUserVisibleFocused " + B3(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        a1 a1Var = this.f226458g;
        if (a1Var != null) {
            a1Var.f226346a.f();
        }
        m2.j("FinderStreamMonitorUIC", "onUserVisibleUnFocused " + B3(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f226455d = oh5.h.a(new m(this));
        this.f226456e = oh5.h.a(new k(this));
        this.f226457f = oh5.h.a(new l(this));
    }
}
