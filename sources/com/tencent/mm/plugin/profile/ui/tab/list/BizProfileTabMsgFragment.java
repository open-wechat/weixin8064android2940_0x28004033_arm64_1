package com.tencent.mm.plugin.profile.ui.tab.list;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTopicFlowView;
import com.tencent.mm.plugin.profile.ui.tab.view.GradientBackgroundRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import hg3.y;
import ie0.a;
import ig3.j;
import ig3.k;
import ig3.l;
import ig3.m;
import ig3.n;
import ig3.p;
import ig3.q;
import ig3.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import me1.g;
import ng3.s;
import nt0.n8;
import ph5.d0;
import wq4.el;
import wq4.fk;
import wq4.fl;
import wq4.hk;
import wq4.sj;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabMsgFragment;", "Lcom/tencent/mm/plugin/profile/ui/tab/list/BaseBizProfileFragment;", "<init>", "()V", "ig3/k", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class BizProfileTabMsgFragment extends BaseBizProfileFragment {

    /* renamed from: i, reason: collision with root package name */
    public final String f145272i = "BizProfileTabMsgFragment";

    /* renamed from: m, reason: collision with root package name */
    public long f145273m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f145274n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f145275o;

    /* renamed from: p, reason: collision with root package name */
    public j f145276p;

    /* renamed from: q, reason: collision with root package name */
    public final sj f145277q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f145278r;

    /* renamed from: s, reason: collision with root package name */
    public s f145279s;

    /* renamed from: t, reason: collision with root package name */
    public GradientBackgroundRecyclerView f145280t;

    public BizProfileTabMsgFragment() {
        sj sjVar = new sj();
        sjVar.f409895d = new LinkedList();
        sjVar.f409898g = new fk();
        this.f145277q = sjVar;
        this.f145278r = new LinkedList();
    }

    @Override // com.tencent.mm.plugin.profile.ui.tab.list.BaseBizProfileFragment, pp2.l4
    public void D() {
        GradientBackgroundRecyclerView gradientBackgroundRecyclerViewS = S();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(gradientBackgroundRecyclerViewS, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabMsgFragment", "onAppBarLayoutExpand", "()V", "Undefined", "scrollToPosition", "(I)V");
        gradientBackgroundRecyclerViewS.Z0(((Integer) arrayList.get(0)).intValue());
        a.f(gradientBackgroundRecyclerViewS, "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabMsgFragment", "onAppBarLayoutExpand", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    public GradientBackgroundRecyclerView S() {
        GradientBackgroundRecyclerView gradientBackgroundRecyclerView = this.f145280t;
        if (gradientBackgroundRecyclerView != null) {
            return gradientBackgroundRecyclerView;
        }
        o.o("mRecyclerView");
        throw null;
    }

    public final ArrayList T(hk hkVar) {
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            if (this.f145275o) {
                return arrayList;
            }
            if (hkVar == null) {
                return arrayList;
            }
            fl flVar = hkVar.f400841r;
            if (flVar != null && !flVar.f399141e.isEmpty()) {
                return new ArrayList(hkVar.f400841r.f399141e);
            }
            return arrayList;
        }
    }

    public void U(hk bizProfileResp) {
        o.g(bizProfileResp, "bizProfileResp");
        hk hkVar = new hk();
        hkVar.f400832f = bizProfileResp.f400832f;
        hkVar.f400841r = bizProfileResp.f400841r;
        this.f145266e = hkVar;
        sj sjVar = bizProfileResp.f400832f;
        this.f145277q.f409898g = sjVar != null ? sjVar.f409898g : null;
    }

    public void V(BizProfileDataFetcher dataFetcher) {
        o.g(dataFetcher, "dataFetcher");
        this.f145265d = dataFetcher;
        P().f145194i.observe(this, new p(this));
        P().f145197o.observe(this, new q(this));
        P().f145199q.observe(this, new r(this));
        P().f145200r.observe(this, new ig3.s(this));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.a1c, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.lqa);
        o.f(viewFindViewById, "findViewById(...)");
        this.f145280t = (GradientBackgroundRecyclerView) viewFindViewById;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("contact") : null;
        h7 h7VarR = n8.b().r();
        o.d(string);
        d3 d3VarN = ((o3) h7VarR).n(string, true);
        GradientBackgroundRecyclerView gradientBackgroundRecyclerViewS = S();
        Context context = getContext();
        o.d(context);
        gradientBackgroundRecyclerViewS.N(new k(context));
        Context context2 = getContext();
        o.d(context2);
        o.d(d3VarN);
        this.f145276p = new j(context2, 0, d3VarN, this.f145273m, this.f145274n, this.f145275o);
        S().setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        GradientBackgroundRecyclerView gradientBackgroundRecyclerViewS2 = S();
        j jVar = this.f145276p;
        if (jVar == null) {
            o.o("mAdapter");
            throw null;
        }
        gradientBackgroundRecyclerViewS2.setAdapter(jVar);
        j jVar2 = this.f145276p;
        if (jVar2 == null) {
            o.o("mAdapter");
            throw null;
        }
        jVar2.f269981x.alive();
        ((HashSet) jVar2.f269977t.f269922a).clear();
        if (this.f145276p == null) {
            o.o("mAdapter");
            throw null;
        }
        P();
        S().setOnScrollToTopListener(new n(this));
        if (O().f400832f != null) {
            j jVar3 = this.f145276p;
            if (jVar3 == null) {
                o.o("mAdapter");
                throw null;
            }
            sj MsgList = O().f400832f;
            o.f(MsgList, "MsgList");
            jVar3.x(MsgList, Integer.valueOf(O().f400832f.f409900i), O().f400832f.f409899h, this.f145278r);
        }
        j jVar4 = this.f145276p;
        if (jVar4 == null) {
            o.o("mAdapter");
            throw null;
        }
        jVar4.f269971n = new ig3.o(this);
        if (!this.f145275o) {
            ArrayList arrayListT = T(O());
            if (!arrayListT.isEmpty()) {
                S().setHasTopic(true);
            }
            Context context3 = getContext();
            o.e(context3, "null cannot be cast to non-null type com.tencent.mm.plugin.profile.ui.ContactInfoUI");
            s sVar = new s((ContactInfoUI) context3, arrayListT);
            this.f145279s = sVar;
            ArrayList arrayList = sVar.f311179d;
            arrayList.clear();
            ArrayList arrayList2 = sVar.f311177b;
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(new y((el) it.next()));
            }
            arrayList.addAll(arrayList3);
            BizProfileTopicFlowView bizProfileTopicFlowView = new BizProfileTopicFlowView(sVar.f311176a);
            bizProfileTopicFlowView.b(sVar);
            bizProfileTopicFlowView.c();
            if (arrayList.isEmpty()) {
                bizProfileTopicFlowView.setVisibility(8);
            } else {
                bizProfileTopicFlowView.setVisibility(0);
            }
            sVar.f311180e = bizProfileTopicFlowView;
            m2.j(sVar.f311178c, "gen topic view, visibility = " + bizProfileTopicFlowView.getVisibility(), null);
            g gVar = S().U1;
            ((LinkedList) gVar.f304428g).remove(bizProfileTopicFlowView);
            gVar.notifyItemRangeChanged(0, 1);
            S().addHeaderView(bizProfileTopicFlowView);
            j jVar5 = this.f145276p;
            if (jVar5 == null) {
                o.o("mAdapter");
                throw null;
            }
            jVar5.f269978u = true;
            s sVar2 = this.f145279s;
            if (sVar2 == null) {
                o.o("topicFlowContract");
                throw null;
            }
            sVar2.f311181f = new l(this);
            sVar2.f311182g = new m(this);
            sVar2.a(T(O()));
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        j jVar = this.f145276p;
        if (jVar == null) {
            o.o("mAdapter");
            throw null;
        }
        jVar.f269981x.dead();
        ((HashSet) jVar.f269977t.f269922a).clear();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
