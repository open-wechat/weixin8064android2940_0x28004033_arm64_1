package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;
import android.os.Bundle;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.view.MusicMvLyricPreludeView;
import com.tencent.mm.plugin.mv.ui.view.MusicMvLyricView;
import com.tencent.mm.plugin.mv.ui.view.MusicMvWxRecyclerView;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.i72;

/* loaded from: classes13.dex */
public final class s1 extends UIComponent {
    public boolean A;
    public boolean B;
    public final com.tencent.mm.sdk.platformtools.q3 C;
    public final i1 D;
    public final j1 E;
    public final f1 F;
    public final l1 G;
    public final GestureDetector H;
    public int I;

    /* renamed from: d */
    public final String f142598d;

    /* renamed from: e */
    public View f142599e;

    /* renamed from: f */
    public final oh5.g f142600f;

    /* renamed from: g */
    public final oh5.g f142601g;

    /* renamed from: h */
    public RecyclerView f142602h;

    /* renamed from: i */
    public final ArrayList f142603i;

    /* renamed from: m */
    public final ArrayList f142604m;

    /* renamed from: n */
    public da3.h1 f142605n;

    /* renamed from: o */
    public int f142606o;

    /* renamed from: p */
    public int f142607p;

    /* renamed from: q */
    public ra5.b f142608q;

    /* renamed from: r */
    public boolean f142609r;

    /* renamed from: s */
    public long f142610s;

    /* renamed from: t */
    public boolean f142611t;

    /* renamed from: u */
    public xa3.u f142612u;

    /* renamed from: v */
    public long f142613v;

    /* renamed from: w */
    public MusicMvLyricPreludeView f142614w;

    /* renamed from: x */
    public long f142615x;

    /* renamed from: y */
    public boolean f142616y;

    /* renamed from: z */
    public boolean f142617z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142598d = "MicroMsg.MusicMvLyricUIC";
        this.f142600f = oh5.h.a(new g1(activity));
        this.f142601g = oh5.h.a(new k1(activity));
        this.f142603i = new ArrayList();
        this.f142604m = new ArrayList();
        this.f142607p = -1;
        new HashMap();
        this.C = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.D = new i1(this);
        this.E = new j1(this, activity);
        this.F = new f1(this);
        this.G = new l1(this);
        this.H = new GestureDetector(getContext(), new h1(this));
    }

    public static final void B3(s1 s1Var, View view) {
        String str = s1Var.f142598d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "_onViewAdded", null);
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.j7o) : null;
        if (recyclerView == null) {
            return;
        }
        ArrayList arrayList = s1Var.f142603i;
        if (arrayList.contains(recyclerView)) {
            return;
        }
        arrayList.add(recyclerView);
        com.tencent.mm.sdk.platformtools.m2.j(str, "lyricList size:%d", Integer.valueOf(arrayList.size()));
        if (((cb3.d) recyclerView.getAdapter()) == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "new MusicLyricAdapter", null);
            cb3.d dVar = new cb3.d(s1Var.D);
            dVar.v(s1Var.f142604m);
            recyclerView.setAdapter(dVar);
        }
        if (((LinearLayoutManager) recyclerView.getLayoutManager()) != null) {
            int i16 = s1Var.f142607p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            RecyclerView recyclerView2 = recyclerView;
            ie0.a.d(recyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC", "_onViewAdded", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC", "_onViewAdded", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
        }
    }

    public static final void C3(s1 s1Var, View view) {
        com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "_onViewRemoved", null);
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.j7o) : null;
        if (recyclerView == null) {
            return;
        }
        s1Var.f142603i.remove(recyclerView);
    }

    public static final void D3(s1 s1Var, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "reportLyricsClickAction:%d", Integer.valueOf(i16));
        Activity context = s1Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        Activity context2 = s1Var.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i72 i72Var = ((n0) zVar.a((AppCompatActivity) context2).a(n0.class)).f142495i;
        if (s1Var.f142612u != null) {
            xa3.j0 j0Var = xa3.j0.f421921a;
            Activity context3 = s1Var.getContext();
            xa3.u uVar = s1Var.f142612u;
            kotlin.jvm.internal.o.d(uVar);
            j0Var.f(context3, i72Var, uVar, i16, 1, 2, (576 & 64) != 0 ? 2 : 0, (576 & 128) != 0 ? 1 : n0Var.D3(), (576 & 256) != 0 ? 1 : n0Var.B3(), (576 & 512) != 0 ? "" : n0Var.C3(), (576 & 1024) != 0 ? 2 : n0Var.E);
        }
    }

    public final MusicMvLyricView E3() {
        return (MusicMvLyricView) ((oh5.n) this.f142600f).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F3() {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.s1.F3():void");
    }

    public final void G3() {
        SwipeBackLayout swipeBackLayout;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(MusicMvMainUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        MusicMvMainUIC musicMvMainUIC = (MusicMvMainUIC) c1VarA;
        View view = this.f142599e;
        if (view != null) {
            m8.f142486c.a(view, ph5.c0.k(Integer.valueOf(R.id.j7o), Integer.valueOf(R.id.k22), Integer.valueOf(R.id.gbk), Integer.valueOf(R.id.gyy), Integer.valueOf(R.id.os8)), 8);
        }
        RecyclerView recyclerView = this.f142602h;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        MusicMvLyricView musicMvLyricViewE3 = E3();
        if (musicMvLyricViewE3 != null) {
            musicMvLyricViewE3.setVisibility(4);
        }
        MusicMvLyricView musicMvLyricViewE32 = E3();
        if (musicMvLyricViewE32 != null) {
            musicMvLyricViewE32.setAlpha(0.0f);
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((e1) zVar.a(activity2).a(e1.class)).f142294g.a();
        View view2 = this.f142599e;
        if (view2 != null) {
            view2.post(new n1(this));
        }
        AppCompatActivity activity3 = getActivity();
        MMFragmentActivity mMFragmentActivity = activity3 instanceof MMFragmentActivity ? (MMFragmentActivity) activity3 : null;
        if (mMFragmentActivity != null && (swipeBackLayout = mMFragmentActivity.getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(false);
        }
        d74.c cVar = musicMvMainUIC.f142168p;
        EffectManager effectManager = cVar != null ? cVar.getEffectManager() : null;
        if (effectManager != null) {
            ra5.b bVar = (ra5.b) effectManager.g(ra5.k.BlurEffect);
            this.f142608q = bVar;
            if (bVar != null) {
                bVar.d(20.0f);
            }
            effectManager.c(this.f142608q);
        }
        d74.c cVar2 = musicMvMainUIC.f142168p;
        if (cVar2 != null) {
            u64.r rVar = ((MultiMediaEffectVideoLayout) cVar2).f164571f;
            o65.i0 i0Var = rVar.f370353h;
            long j16 = rVar.f370362q;
            i0Var.getClass();
            i0Var.e(new o65.t(i0Var, j16));
        }
        View view3 = this.f142599e;
        if (view3 != null) {
            view3.post(new p1(this));
        }
        this.f142609r = true;
    }

    public final void I3(View view, xa3.u musicMv) {
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        String str = this.f142598d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "selectView", null);
        this.f142599e = view;
        MusicMvLyricView musicMvLyricViewE3 = E3();
        if (musicMvLyricViewE3 != null) {
            musicMvLyricViewE3.setEventListener(null);
        }
        this.f142602h = view != null ? (RecyclerView) view.findViewById(R.id.j7o) : null;
        MusicMvLyricView musicMvLyricViewE32 = E3();
        if (musicMvLyricViewE32 != null) {
            musicMvLyricViewE32.setEventListener(this.E);
        }
        this.f142612u = musicMv;
        MusicMvLyricPreludeView musicMvLyricPreludeView = view != null ? (MusicMvLyricPreludeView) view.findViewById(R.id.j7n) : null;
        this.f142614w = musicMvLyricPreludeView;
        if (musicMvLyricPreludeView != null) {
            musicMvLyricPreludeView.setOnClickListener(new q1(this));
        }
        if (this.f142616y) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "show prelude lyric, hide lyricRV", null);
            RecyclerView recyclerView = this.f142602h;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            MusicMvLyricPreludeView musicMvLyricPreludeView2 = this.f142614w;
            if (musicMvLyricPreludeView2 != null) {
                musicMvLyricPreludeView2.setVisibility(0);
                return;
            }
            return;
        }
        if (!this.f142617z || this.A) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "in 3 second, hide lyricRV", null);
        RecyclerView recyclerView2 = this.f142602h;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setVisibility(4);
    }

    public final void J3(i72 i72Var, da3.h1 h1Var, boolean z16) {
        da3.f1 f1VarD;
        String string;
        StringBuilder sb6 = new StringBuilder("setSongInfo lyricObj.sentenceSize :");
        sb6.append(h1Var != null ? Integer.valueOf(h1Var.e()) : null);
        sb6.append(", lyricList size:");
        ArrayList<RecyclerView> arrayList = this.f142603i;
        sb6.append(arrayList.size());
        sb6.append(", isFromFilterLyric:");
        sb6.append(z16);
        String string2 = sb6.toString();
        String str = this.f142598d;
        com.tencent.mm.sdk.platformtools.m2.j(str, string2, null);
        if (i72Var != null && (string = i72Var.getString(0)) != null) {
            MusicMvLyricView musicMvLyricViewE3 = E3();
            String string3 = i72Var.getString(1);
            String string4 = i72Var.getString(8);
            musicMvLyricViewE3.getClass();
            com.tencent.mm.plugin.mv.ui.view.a3 a3Var = musicMvLyricViewE3.f142885w;
            a3Var.getClass();
            a3Var.f142965a = string;
            if (string3 == null) {
                string3 = "";
            }
            a3Var.f142966b = string3;
            if (string4 == null) {
                string4 = "";
            }
            a3Var.f142967c = string4;
            musicMvLyricViewE3.b();
        }
        boolean z17 = this.B;
        ArrayList arrayList2 = this.f142604m;
        if (z17 && arrayList2.size() >= 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "current lyrics is filter lyric, not to update", null);
            return;
        }
        this.B = z16;
        arrayList2.clear();
        this.f142605n = h1Var;
        if (h1Var != null) {
            int iE = h1Var.e();
            for (int i16 = 0; i16 < iE; i16++) {
                String str2 = h1Var.d(i16).f209457b;
                if (str2 == null) {
                    str2 = "";
                }
                arrayList2.add(str2);
            }
        }
        E3().setLyricObj(h1Var);
        this.f142615x = 0L;
        if (arrayList2.size() > 0) {
            da3.h1 h1Var2 = this.f142605n;
            Long lValueOf = (h1Var2 == null || (f1VarD = h1Var2.d(0)) == null) ? null : Long.valueOf(f1VarD.f209456a);
            kotlin.jvm.internal.o.e(lValueOf, "null cannot be cast to non-null type kotlin.Long");
            this.f142615x = lValueOf.longValue();
            com.tencent.mm.sdk.platformtools.m2.j(str, "setSongInfo preludeLen:" + this.f142615x + " ms", null);
            if (this.f142615x >= 3000) {
                RecyclerView recyclerView = this.f142602h;
                if (recyclerView != null) {
                    recyclerView.setVisibility(4);
                }
                this.f142616y = true;
                MusicMvLyricPreludeView musicMvLyricPreludeView = this.f142614w;
                if (musicMvLyricPreludeView != null) {
                    musicMvLyricPreludeView.setVisibility(0);
                    musicMvLyricPreludeView.f(0L);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "setSongInfo startAnim:" + this.f142615x + " ms", null);
                }
            }
        }
        if (!this.B && !this.f142617z) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "set timeout", null);
            this.f142617z = true;
            RecyclerView recyclerView2 = this.f142602h;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(4);
            }
            this.C.postDelayed(new r1(this), 3000L);
        }
        for (RecyclerView recyclerView3 : arrayList) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "update lyricLines:%d", Integer.valueOf(arrayList2.size()));
            cb3.d dVar = (cb3.d) recyclerView3.getAdapter();
            if (dVar != null) {
                dVar.v(arrayList2);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        MusicMvLyricView musicMvLyricViewE3 = E3();
        boolean z16 = false;
        if (musicMvLyricViewE3 != null && musicMvLyricViewE3.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16) {
            return super.onBackPressed();
        }
        F3();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        com.tencent.mm.sdk.platformtools.m2.j(this.f142598d, "onCreateAfter", null);
        WxRecyclerView lyricRv = E3().getLyricRv();
        if (lyricRv != null) {
            lyricRv.setOnTouchListener(new m1(this));
        }
        oh5.g gVar = this.f142601g;
        MusicMvWxRecyclerView musicMvWxRecyclerView = (MusicMvWxRecyclerView) ((oh5.n) gVar).getValue();
        if (musicMvWxRecyclerView != null) {
            musicMvWxRecyclerView.setOnHierarchyChangeListener(this.F);
        }
        MusicMvWxRecyclerView musicMvWxRecyclerView2 = (MusicMvWxRecyclerView) ((oh5.n) gVar).getValue();
        if (musicMvWxRecyclerView2 == null) {
            return;
        }
        musicMvWxRecyclerView2.setChangeListener(this.G);
    }
}
