package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingFinderProfileEvent;
import com.tencent.mm.plugin.finder.convert.ps;
import com.tencent.mm.plugin.finder.convert.us;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import gf5.jx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.e54;
import wq4.eq0;
import wq4.g81;
import wq4.ss0;
import wq4.ts0;

/* loaded from: classes2.dex */
public final class FinderProfileTingAudioWithCollectionUIC extends kl {

    /* renamed from: i, reason: collision with root package name */
    public g32.n6 f116557i;

    /* renamed from: m, reason: collision with root package name */
    public int f116558m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f116559n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileTingAudioWithCollectionUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116557i = ((FinderProfileTingAudioFragment) fragment).f116546t;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f116559n = new IListener<TingFinderProfileEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingAudioWithCollectionUIC$tingFinderProfileEvent$1
            {
                this.__eventId = 1837692789;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TingFinderProfileEvent event = (TingFinderProfileEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.TingAudioWithCollectionUIC", "tingFinderProfileEvent type " + event.f52234g.f214608a + ", listType = " + event.f52234g.f214609b, null);
                if (kotlin.jvm.internal.o.b(event.f52234g.f214608a, "refreshList") && kotlin.jvm.internal.o.b(event.f52234g.f214609b, "audio")) {
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    jj jjVar = new jj(this.f116560d);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(jjVar, 1000L, false);
                }
                return false;
            }
        };
    }

    public static final String E3(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC) {
        Activity context = finderProfileTingAudioWithCollectionUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final void F3(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC, e54 e54Var) {
        finderProfileTingAudioWithCollectionUIC.getClass();
        ((o00.e) bv4.n0.c(o00.e.class)).getClass();
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Activity context = finderProfileTingAudioWithCollectionUIC.getContext();
        jx jxVarA = nj2.a.a(e54Var);
        boolean z16 = finderProfileTingAudioWithCollectionUIC.isSelf() && finderProfileTingAudioWithCollectionUIC.isSelfFlag();
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        bv4.m mVarC = bv4.n0.c(o00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        o00.e.pd((o00.e) mVarC, context, jxVarA.toByteArray(), z16, null, 8, null);
    }

    public final void G3() {
        oh5.f0 f0Var;
        View viewFindViewById;
        ArrayList arrayList;
        LinkedList<ss0> list;
        com.tencent.mm.protobuf.f fVar = this.f116557i.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        int i16 = ((eq0) fVar).f398388h;
        TextView textView = (TextView) findViewById(R.id.o9i);
        if (textView != null) {
            textView.setText(getResources().getString(R.string.f0c, Integer.valueOf(i16)));
            com.tencent.mm.ui.sj.a(textView);
        }
        TextView textView2 = (TextView) findViewById(R.id.o9h);
        if (textView2 != null) {
            textView2.setVisibility(this.f116557i.Q().size() > 4 ? 0 : 8);
            com.tencent.mm.ui.sj.a(textView2);
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(textView2, "profile_whole");
            aVar.ae(textView2, 40, 25496);
            aVar.da(textView2, new fj(this));
        }
        ts0 ts0VarR = this.f116557i.R();
        this.f116558m = ts0VarR != null ? ts0VarR.getInteger(1) : 0;
        TextView textView3 = (TextView) findViewById(R.id.o8z);
        if (textView3 != null) {
            textView3.setText(getResources().getString(R.string.f0b, Integer.valueOf(this.f116558m)));
            com.tencent.mm.ui.sj.a(textView3);
        }
        TextView textView4 = (TextView) findViewById(R.id.f43487o90);
        if (textView4 != null) {
            textView4.setVisibility(this.f116558m > 8 ? 0 : 8);
            com.tencent.mm.ui.sj.a(textView4);
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.pe(textView4, "profile_whole");
            aVar2.ae(textView4, 40, 25496);
            aVar2.da(textView4, new gj(this));
        }
        View viewFindViewById2 = findViewById(R.id.d0v);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initTitle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initTitle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = findViewById(R.id.d1c);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initTitle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initTitle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TingAudioWithCollectionUIC", "initTitle: audioCount=" + i16 + ", collectionCount=" + this.f116558m, null);
        ArrayList arrayList4 = new ArrayList(ph5.n0.I0(this.f116557i.Q(), 4));
        View viewFindViewById4 = findViewById(R.id.o9k);
        if (arrayList4.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TingAudioWithCollectionUIC", "initAudioListLayout for empty.", null);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initAudioListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initAudioListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initAudioListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initAudioListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.protobuf.f fVar2 = this.f116557i.f235599i.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
            e54 e54Var = ((eq0) fVar2).f398390m;
            if (e54Var == null || (viewFindViewById = findViewById(R.id.o9h)) == null) {
                f0Var = null;
            } else {
                viewFindViewById.setOnClickListener(new yi(this, e54Var));
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.TingAudioWithCollectionUIC", "initAudioListLayout: all audio category item is null", null);
                View viewFindViewById5 = findViewById(R.id.o9h);
                if (viewFindViewById5 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById5, arrayList7.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initAudioListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initAudioListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            RecyclerView recyclerView = (RecyclerView) findViewById(R.id.o9j);
            if (recyclerView != null) {
                recyclerView.setNestedScrollingEnabled(false);
                final Activity context = getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingAudioWithCollectionUIC$initAudioListLayout$3$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    /* renamed from: canScrollVertically */
                    public boolean getF116385r() {
                        return false;
                    }
                });
                WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingAudioWithCollectionUIC$initAudioListLayout$3$2
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        boolean z16 = false;
                        if (type != nj2.c.class.hashCode()) {
                            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                            com.tencent.mm.sdk.platformtools.m2.o("Finder.TingAudioWithCollectionUIC", "type invalid", new Object[0]);
                            return new com.tencent.mm.plugin.finder.convert.l2();
                        }
                        if (this.this$0.isSelf() && this.this$0.isSelfFlag()) {
                            z16 = true;
                        }
                        return new us(z16);
                    }
                }, arrayList4, false);
                wxRecyclerAdapter.f20416o = new zi(this);
                recyclerView.setAdapter(wxRecyclerAdapter);
            }
        }
        ts0 ts0VarR2 = this.f116557i.R();
        if (ts0VarR2 == null || (list = ts0VarR2.getList(0)) == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (ss0 ss0Var : list) {
                kotlin.jvm.internal.o.d(ss0Var);
                arrayList.add(new nj2.b(ss0Var));
            }
        }
        ArrayList arrayList8 = new ArrayList(ph5.n0.I0(arrayList, 8));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TingAudioWithCollectionUIC", "initCollectionListLayout: originDataListSize=" + arrayList.size(), null);
        View viewFindViewById6 = findViewById(R.id.f43489o92);
        if (arrayList8.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TingAudioWithCollectionUIC", "initCollectionListLayout for empty.", null);
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(viewFindViewById6, arrayList9.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initCollectionListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initCollectionListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(viewFindViewById6, arrayList10.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initCollectionListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initCollectionListLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById7 = findViewById(R.id.f43487o90);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setOnClickListener(new aj(this, arrayList));
            }
            RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.f43488o91);
            if (recyclerView2 != null) {
                recyclerView2.N(new bj());
                recyclerView2.setNestedScrollingEnabled(false);
                recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                WxRecyclerAdapter wxRecyclerAdapter2 = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingAudioWithCollectionUIC$initCollectionListLayout$2$2
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        if (type == nj2.b.class.hashCode()) {
                            return new ps(false, null);
                        }
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                        com.tencent.mm.sdk.platformtools.m2.o("Finder.TingAudioWithCollectionUIC", "type invalid", new Object[0]);
                        return new com.tencent.mm.plugin.finder.convert.l2();
                    }
                }, arrayList8, false);
                wxRecyclerAdapter2.f20416o = new cj(this);
                recyclerView2.setAdapter(wxRecyclerAdapter2);
            }
        }
        TextView textView5 = (TextView) findViewById(R.id.ili);
        if (textView5 != null) {
            textView5.setText(R.string.f47781el3);
        }
        TextView textView6 = (TextView) findViewById(R.id.ili);
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        View viewFindViewById8 = findViewById(R.id.ilg);
        if (viewFindViewById8 != null) {
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(viewFindViewById8, arrayList11.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initNoMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initNoMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        g32.n6 n6Var = this.f116557i;
        g81 g81VarS = n6Var.S();
        com.tencent.mm.protobuf.f fVar3 = n6Var.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        g81 g81Var = ((eq0) fVar3).f398394q;
        StringBuilder sb6 = new StringBuilder("initMusicPostLayout canPostTingMusic:");
        sb6.append(n6Var.O());
        sb6.append(' ');
        sb6.append(g81VarS != null);
        sb6.append(", canShowAudioManageEntrance:");
        sb6.append(n6Var.P());
        sb6.append(' ');
        sb6.append(g81Var != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TingAudioWithCollectionUIC", sb6.toString(), null);
        if (((!n6Var.O() || g81VarS == null) && (!n6Var.P() || g81Var == null)) || !isSelf() || !isSelfFlag()) {
            View viewFindViewById9 = findViewById(R.id.g0_);
            if (viewFindViewById9 == null) {
                return;
            }
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(viewFindViewById9, arrayList12.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initTingPostLayout", "(Lcom/tencent/mm/plugin/finder/cgi/NetSceneFinderTingAudioUserPage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC", "initTingPostLayout", "(Lcom/tencent/mm/plugin/finder/cgi/NetSceneFinderTingAudioUserPage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.g0_);
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            TextView textView7 = (TextView) frameLayout.findViewById(R.id.f41442g00);
            if (textView7 != null) {
                com.tencent.mm.ui.tools.l6.a(textView7);
                if (!n6Var.O() || g81VarS == null) {
                    textView7.setVisibility(8);
                    StringBuilder sb7 = new StringBuilder("gotoLiteApp canPostTingMusic:");
                    sb7.append(n6Var.O());
                    sb7.append(' ');
                    sb7.append(g81VarS != null);
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.TingAudioWithCollectionUIC", sb7.toString(), null);
                } else {
                    textView7.setText(R.string.ezq);
                    textView7.setVisibility(0);
                    textView7.setOnClickListener(new dj(this, g81VarS));
                }
            }
            TextView textView8 = (TextView) frameLayout.findViewById(R.id.fzc);
            if (textView8 != null) {
                com.tencent.mm.ui.tools.l6.a(textView8);
                textView8.setText(textView8.getContext().getResources().getString(R.string.ez5));
                if (n6Var.P() && g81Var != null) {
                    textView8.setVisibility(0);
                    textView8.setOnClickListener(new ej(this, g81Var));
                    return;
                }
                textView8.setVisibility(8);
                StringBuilder sb8 = new StringBuilder("gotoLiteApp canShowMusicManageEntrance:");
                sb8.append(n6Var.P());
                sb8.append(' ');
                sb8.append(g81Var != null);
                com.tencent.mm.sdk.platformtools.m2.s("Finder.TingAudioWithCollectionUIC", sb8.toString(), null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b7l;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 999 && i17 == -1) {
            int intExtra = intent != null ? intent.getIntExtra("key_audio_collection_count", 0) : 0;
            if (intExtra <= 0 || intExtra == this.f116558m) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TingAudioWithCollectionUIC", "onActivityResult: reset collection count new=" + intExtra + ", old=" + this.f116558m, null);
            this.f116558m = intExtra;
            TextView textView = (TextView) findViewById(R.id.o8z);
            if (textView == null) {
                return;
            }
            textView.setText(getResources().getString(R.string.f0b, Integer.valueOf(this.f116558m)));
        }
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        G3();
        if (isSelf() && isSelfFlag()) {
            this.f116559n.alive();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (isSelf() && isSelfFlag()) {
            this.f116559n.dead();
        }
    }
}
