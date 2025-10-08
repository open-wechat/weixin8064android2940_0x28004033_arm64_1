package com.tencent.mm.plugin.finder.member.area.uic;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.feed.bl;
import com.tencent.mm.plugin.finder.feed.cl;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberFeedLoader;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberAreaTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import dl.ha;
import hf2.c1;
import hf2.d1;
import hf2.e1;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import wq4.n94;

/* loaded from: classes2.dex */
public final class FinderMemberVideoTabContentUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public String f114192d;

    /* renamed from: e, reason: collision with root package name */
    public String f114193e;

    /* renamed from: f, reason: collision with root package name */
    public int f114194f;

    /* renamed from: g, reason: collision with root package name */
    public int f114195g;

    /* renamed from: h, reason: collision with root package name */
    public String f114196h;

    /* renamed from: i, reason: collision with root package name */
    public n94 f114197i;

    /* renamed from: m, reason: collision with root package name */
    public final g f114198m;

    /* renamed from: n, reason: collision with root package name */
    public final FinderMemberVideoTabContentUIC$feedProgressListener$1 f114199n;

    /* renamed from: o, reason: collision with root package name */
    public final g f114200o;

    /* renamed from: p, reason: collision with root package name */
    public final g f114201p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.member.area.uic.FinderMemberVideoTabContentUIC$feedProgressListener$1] */
    public FinderMemberVideoTabContentUIC(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f114192d = "";
        this.f114193e = "";
        this.f114196h = "";
        this.f114198m = h.a(new d1(this));
        final b0 b0Var = b0.f50648d;
        this.f114199n = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.member.area.uic.FinderMemberVideoTabContentUIC$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                m2.j(d05.o.TAG, sb6.toString(), null);
                ((FinderMemberFeedLoader) ((n) this.f114202d.f114201p).getValue()).updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        this.f114200o = h.a(new e1(this, fragment));
        this.f114201p = h.a(new c1(this));
    }

    public final bl B3() {
        return (bl) ((n) this.f114198m).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ado;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        String str3;
        alive();
        Fragment fragment = getFragment();
        FinderMemberAreaTabFragment finderMemberAreaTabFragment = fragment instanceof FinderMemberAreaTabFragment ? (FinderMemberAreaTabFragment) fragment : null;
        String str4 = "";
        if (finderMemberAreaTabFragment == null || (str = finderMemberAreaTabFragment.f114460t) == null) {
            str = "";
        }
        this.f114192d = str;
        Fragment fragment2 = getFragment();
        FinderMemberAreaTabFragment finderMemberAreaTabFragment2 = fragment2 instanceof FinderMemberAreaTabFragment ? (FinderMemberAreaTabFragment) fragment2 : null;
        if (finderMemberAreaTabFragment2 == null || (str2 = finderMemberAreaTabFragment2.f114462v) == null) {
            str2 = "";
        }
        this.f114193e = str2;
        Fragment fragment3 = getFragment();
        if (fragment3 instanceof FinderMemberAreaTabFragment) {
        }
        Fragment fragment4 = getFragment();
        FinderMemberAreaTabFragment finderMemberAreaTabFragment3 = fragment4 instanceof FinderMemberAreaTabFragment ? (FinderMemberAreaTabFragment) fragment4 : null;
        this.f114194f = finderMemberAreaTabFragment3 != null ? finderMemberAreaTabFragment3.f114461u : 0;
        Fragment fragment5 = getFragment();
        FinderMemberAreaTabFragment finderMemberAreaTabFragment4 = fragment5 instanceof FinderMemberAreaTabFragment ? (FinderMemberAreaTabFragment) fragment5 : null;
        this.f114195g = finderMemberAreaTabFragment4 != null ? finderMemberAreaTabFragment4.f114463w : 0;
        Fragment fragment6 = getFragment();
        FinderMemberAreaTabFragment finderMemberAreaTabFragment5 = fragment6 instanceof FinderMemberAreaTabFragment ? (FinderMemberAreaTabFragment) fragment6 : null;
        if (finderMemberAreaTabFragment5 != null && (str3 = finderMemberAreaTabFragment5.f114464x) != null) {
            str4 = str3;
        }
        this.f114196h = str4;
        Fragment fragment7 = getFragment();
        if (fragment7 instanceof FinderMemberAreaTabFragment) {
        }
        Fragment fragment8 = getFragment();
        if (fragment8 instanceof FinderMemberAreaTabFragment) {
        }
        Fragment fragment9 = getFragment();
        FinderMemberAreaTabFragment finderMemberAreaTabFragment6 = fragment9 instanceof FinderMemberAreaTabFragment ? (FinderMemberAreaTabFragment) fragment9 : null;
        this.f114197i = finderMemberAreaTabFragment6 != null ? finderMemberAreaTabFragment6.f114465y : null;
        ((FinderMemberFeedLoader) ((n) this.f114201p).getValue()).setLastBuffer(null);
        g gVar = this.f114200o;
        ((cl) ((n) gVar).getValue()).N(B3());
        B3().n((cl) ((n) gVar).getValue());
        Fragment fragment10 = getFragment();
        if (fragment10 != null) {
            androidx.lifecycle.c1 c1VarA = z.f207384a.b(fragment10).a(jz.class);
            o.f(c1VarA, "get(...)");
            h42.n nVarM3 = ((jz) c1VarA).M3(-1);
            if (nVarM3 != null) {
                nVarM3.d(((cl) ((n) gVar).getValue()).f101166n.getRecyclerView());
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().onDetach();
        dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        B3().getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        B3().getClass();
    }
}
