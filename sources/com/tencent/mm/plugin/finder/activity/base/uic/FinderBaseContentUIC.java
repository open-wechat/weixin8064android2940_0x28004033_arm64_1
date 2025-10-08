package com.tencent.mm.plugin.finder.activity.base.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedStickyEvent;
import com.tencent.mm.autogen.events.FinderTopicEvent;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import dl.nd;
import i22.j0;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import wq4.sw0;
import wq4.vr2;
import y32.c;

/* loaded from: classes2.dex */
public abstract class FinderBaseContentUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public int f96033d;

    /* renamed from: e, reason: collision with root package name */
    public String f96034e;

    /* renamed from: f, reason: collision with root package name */
    public String f96035f;

    /* renamed from: g, reason: collision with root package name */
    public long f96036g;

    /* renamed from: h, reason: collision with root package name */
    public String f96037h;

    /* renamed from: i, reason: collision with root package name */
    public sw0 f96038i;

    /* renamed from: m, reason: collision with root package name */
    public final g f96039m;

    /* renamed from: n, reason: collision with root package name */
    public final FinderBaseContentUIC$finderTopicInfoListener$1 f96040n;

    /* renamed from: o, reason: collision with root package name */
    public final FinderBaseContentUIC$feedStickyListener$1 f96041o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC$finderTopicInfoListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC$feedStickyListener$1] */
    public FinderBaseContentUIC(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f96034e = "";
        this.f96039m = h.a(new b22.o(this));
        final b0 b0Var = b0.f50648d;
        this.f96040n = new IListener<FinderTopicEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC$finderTopicInfoListener$1
            {
                this.__eventId = 1705444769;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTopicEvent event = (FinderTopicEvent) iEvent;
                o.g(event, "event");
                nd ndVar = event.f51680g;
                int i16 = ndVar != null ? ndVar.f213662b : -1;
                m2.j(d05.o.TAG, "FinderTopicEvent : " + i16, null);
                FinderBaseContentUIC finderBaseContentUIC = this.f96043d;
                if (i16 != 0 && i16 != -4056 && i16 != -4058 && i16 != -4063) {
                    finderBaseContentUIC.M3();
                    return true;
                }
                if (i16 != 0) {
                    return true;
                }
                finderBaseContentUIC.f96038i = null;
                finderBaseContentUIC.N3(null);
                return true;
            }
        };
        this.f96041o = new IListener<FeedStickyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC$feedStickyListener$1
            {
                this.__eventId = -1128941181;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedStickyEvent event = (FeedStickyEvent) iEvent;
                o.g(event, "event");
                if (event.f51599g.f213265a != 1001) {
                    return false;
                }
                this.f96042d.L3(event);
                return false;
            }
        };
    }

    public int B3(int i16) {
        if (i16 >= 3) {
            return 12;
        }
        return G3();
    }

    public int C3() {
        return 59;
    }

    public int D3() {
        return 1;
    }

    public abstract FinderTabUIC E3();

    public String F3() {
        String stringExtra = getIntent().getStringExtra("key_activity_name");
        return stringExtra == null ? "" : stringExtra;
    }

    public int G3() {
        return 7;
    }

    public final c I3() {
        return (c) ((n) this.f96039m).getValue();
    }

    public boolean J3() {
        return this.f96033d == 2;
    }

    public boolean K3() {
        return this instanceof j0;
    }

    public abstract void L3(FeedStickyEvent feedStickyEvent);

    public abstract void M3();

    public abstract void N3(sw0 sw0Var);

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ado;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        int i16 = 1;
        if (getFragment() instanceof FinderHomeTabFragment) {
            Fragment fragment = getFragment();
            o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment");
            int i17 = ((FinderHomeTabFragment) fragment).f121580p;
            m2.j(d05.o.TAG, "convertInnerTabType : " + i17, null);
            i16 = 1 + i17;
        }
        this.f96033d = i16;
        this.f96036g = getIntent().getLongExtra("key_activity_id", 0L);
        if (this.f96033d >= 3 && (getFragment() instanceof FinderActivityFragment)) {
            Fragment fragment2 = getFragment();
            o.e(fragment2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment");
            this.f96036g = ((FinderActivityFragment) fragment2).f96045u;
        }
        this.f96037h = getIntent().getStringExtra("key_encrypted_topic_id");
        this.f96034e = F3();
        this.f96035f = getIntent().getStringExtra("key_by_pass_info");
        AppCompatActivity activity = getActivity();
        o.g(activity, "activity");
        vr2 vr2Var = (vr2) ((com.tencent.mm.plugin.finder.activity.uic.o) z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.activity.uic.o.class)).f11289d;
        this.f96038i = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
        alive();
        alive();
        setCoveredStyle();
        m2.j(d05.o.TAG, "topic:" + this.f96034e + " topicType:" + G3() + " innerTabType:" + this.f96033d + " eventTopicId:" + this.f96036g + " encryptedEventTopicId:" + this.f96037h, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            ((jz) z.f207384a.b(fragment).a(jz.class)).getClass();
            ((jz) z.f207384a.b(fragment).a(jz.class)).onDestroy();
        }
        super.onPreDestroyed();
        dead();
        dead();
    }

    public void setCoveredStyle() {
    }
}
