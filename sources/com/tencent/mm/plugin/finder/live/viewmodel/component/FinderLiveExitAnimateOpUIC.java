package com.tencent.mm.plugin.finder.live.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedLiveFeedExposeEvent;
import com.tencent.mm.autogen.events.FinderFluentSwitchInterceptEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import d15.v;
import dl.ib;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import qb2.k4;
import qb2.nc;
import rg0.j1;
import wd2.e;
import wd2.f;
import xd2.n;
import y72.m;
import yc2.p0;
import yc2.t3;
import z22.n0;

/* loaded from: classes3.dex */
public final class FinderLiveExitAnimateOpUIC extends UIComponent {

    /* renamed from: d */
    public final String f110543d;

    /* renamed from: e */
    public boolean f110544e;

    /* renamed from: f */
    public boolean f110545f;

    /* renamed from: g */
    public k4 f110546g;

    /* renamed from: h */
    public long f110547h;

    /* renamed from: i */
    public ViewGroup f110548i;

    /* renamed from: m */
    public boolean f110549m;

    /* renamed from: n */
    public int f110550n;

    /* renamed from: o */
    public int f110551o;

    /* renamed from: p */
    public n0 f110552p;

    /* renamed from: q */
    public boolean f110553q;

    /* renamed from: r */
    public int f110554r;

    /* renamed from: s */
    public final IListener f110555s;

    /* renamed from: t */
    public final IListener f110556t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveExitAnimateOpUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f110543d = "FinderLiveExitAnimateOp@" + hashCode() + '}';
        this.f110554r = 1;
        final b0 b0Var = b0.f50648d;
        this.f110555s = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC$voipCallEvent$1
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent event = (VoipEvent) iEvent;
                o.g(event, "event");
                if (!j1.a() || event.f52286g.f214525b != 3) {
                    return false;
                }
                this.f110558d.f110545f = true;
                return true;
            }
        };
        this.f110556t = new IListener<FinderFluentSwitchInterceptEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC$interceptEvent$1
            {
                this.__eventId = 1375150718;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderFluentSwitchInterceptEvent event = (FinderFluentSwitchInterceptEvent) iEvent;
                o.g(event, "event");
                ib ibVar = event.f51624g;
                if (ibVar == null) {
                    return false;
                }
                boolean z16 = ibVar.f213139a;
                FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC = this.f110557d;
                finderLiveExitAnimateOpUIC.f110549m = z16;
                m2.j(finderLiveExitAnimateOpUIC.f110543d, "receive FinderFluentSwitchInterceptEvent isEventIntercept: " + finderLiveExitAnimateOpUIC.f110549m, null);
                return true;
            }
        };
    }

    public final void B3(String str) {
        m.f432745a.d();
        C3(str);
    }

    public final void C3(String str) {
        m2.j(this.f110543d, "notifyFinish source: " + str + " start finish", null);
        this.f110544e = true;
        getActivity().finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:629:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:976:0x09d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D3() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2804
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC.D3():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws JSONException {
        this.f110553q = true;
        nc ncVar = nc.f334681a;
        Integer num = nc.C;
        if (num != null) {
            if (!(num.intValue() > 0)) {
                num = null;
            }
            if (num != null) {
                num.intValue();
                bv4.m mVarC = bv4.n0.c(p0.class);
                o.f(mVarC, "getService(...)");
                p0 p0Var = (p0) mVarC;
                Activity context = getContext();
                t3 t3Var = t3.f434559q;
                n nVar = nc.D;
                p0.Qe(p0Var, context, t3Var, nVar != null ? nVar.f422715k : null, false, null, 24, null);
                m2.j(this.f110543d, "#onBackPressed exit reportQuitLive CloseTypeSystemBackButton", null);
            }
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        super.onBeforeFinish(intent);
        m2.j(this.f110543d, "onBeforeFinish feedId: " + this.f110547h, null);
        FeedLiveFeedExposeEvent feedLiveFeedExposeEvent = new FeedLiveFeedExposeEvent();
        feedLiveFeedExposeEvent.f51595g.f212790a = this.f110547h;
        feedLiveFeedExposeEvent.e();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        k4 k4Var;
        this.f110546g = k4.A.a(getIntent());
        this.f110547h = getIntent().getLongExtra("CURRENT_FEED_ID", 0L);
        n0 n0Var = (n0) getActivity().getWindow().getDecorView().findViewById(R.id.swk);
        this.f110552p = n0Var;
        if (n0Var != null) {
            n0Var.setDragListener(new f(this));
        }
        if (this.f110547h == 0 && (k4Var = this.f110546g) != null) {
            FinderObject finderObject = k4Var.f334550p;
            long id6 = finderObject != null ? finderObject.getId() : 0L;
            this.f110547h = id6;
            if (id6 == 0 && k4Var.f334544j.size() > 0) {
                this.f110547h = ((LiveConfig) k4Var.f334544j.get(0)).f64551s;
            }
        }
        v vVarA = v.f207547g.a(String.valueOf(this.f110547h));
        this.f110551o = vVarA != null ? vVarA.hashCode() : 0;
        m2.j(this.f110543d, "onCreate currentFeedId: " + this.f110547h + " performerDirectorHashCode: " + this.f110551o, null);
        View viewFindViewById = getActivity().findViewById(R.id.gd9);
        o.f(viewFindViewById, "findViewById(...)");
        this.f110548i = (ViewGroup) viewFindViewById;
        this.f110555s.alive();
        this.f110556t.alive();
        m mVar = m.f432745a;
        m.f432747c = false;
        m.f432748d = false;
        m.f432750f = false;
        m.f432749e = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j(this.f110543d, "onDestroy", null);
        this.f110555s.dead();
        this.f110556t.dead();
        m.f432748d = true;
        m.f432750f = false;
        ah0.v.T(1000L, new e(this));
    }
}
