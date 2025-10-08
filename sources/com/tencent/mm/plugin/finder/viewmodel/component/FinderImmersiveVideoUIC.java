package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.gallery.FinderGalleryFragment;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.q04;

/* loaded from: classes2.dex */
public final class FinderImmersiveVideoUIC extends UIComponent {

    /* renamed from: d */
    public final oh5.g f125577d;

    /* renamed from: e */
    public final oh5.g f125578e;

    /* renamed from: f */
    public View f125579f;

    /* renamed from: g */
    public final FakeFeedLoader f125580g;

    /* renamed from: h */
    public final FinderImmersiveVideoUIC$feedProgressListener$1 f125581h;

    /* renamed from: i */
    public final FinderImmersiveVideoUIC$feedDeleteListener$1 f125582i;

    /* renamed from: m */
    public final oh5.g f125583m;

    /* renamed from: n */
    public final up f125584n;

    /* renamed from: o */
    public final oh5.g f125585o;

    /* renamed from: p */
    public final oh5.g f125586p;

    /* renamed from: q */
    public c75.s0 f125587q;

    /* renamed from: r */
    public final oh5.g f125588r;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/finder/viewmodel/component/FinderImmersiveVideoUIC$FakeFeedLoader", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public final class FakeFeedLoader extends BaseFinderFeedLoader {
        public FakeFeedLoader() {
            super(null, 1, null);
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
        public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
            return new gp();
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
        public boolean isObservePostEvent() {
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$feedDeleteListener$1] */
    public FinderImmersiveVideoUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125577d = oh5.h.a(new ip(this));
        this.f125578e = oh5.h.a(new lp(this));
        this.f125580g = new FakeFeedLoader();
        final Activity context = getContext();
        this.f125581h = new IListener<FeedPostProgressEvent>(context) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$feedProgressListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((MMFinderUI) context);
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                int i16 = FinderGalleryFragment.B;
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGalleryFragment", sb6.toString(), null);
                this.f125590d.f125580g.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125582i = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new kp(this.f125589d, event));
                return false;
            }
        };
        this.f125583m = oh5.h.a(new jp(this));
        this.f125584n = new up(this, getActivity());
        this.f125585o = oh5.h.a(new xp(this));
        this.f125586p = oh5.h.a(new hp(this));
        this.f125588r = oh5.h.a(new vp(this));
    }

    public final y32.r B3() {
        return (y32.r) this.f125577d.getValue();
    }

    public final com.tencent.mm.plugin.finder.convert.hk C3() {
        return (com.tencent.mm.plugin.finder.convert.hk) this.f125583m.getValue();
    }

    public final RecyclerView D3() {
        return (RecyclerView) this.f125588r.getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws JSONException {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderItem finderItem = ((oo) zVar.a((AppCompatActivity) context).a(oo.class)).f127309e;
        if (finderItem != null && finderItem.getMediaType() == 4) {
            this.f125584n.M((wp) ((oh5.n) this.f125585o).getValue());
            alive();
            alive();
            FinderImmersiveVideoUIC$onCreate$adapter$2 finderImmersiveVideoUIC$onCreate$adapter$2 = new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$onCreate$adapter$2
                public FinderImmersiveVideoUIC$onCreate$adapter$2() {
                }

                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return this.this$0.C3();
                }
            };
            FakeFeedLoader fakeFeedLoader = this.f125580g;
            D3().setAdapter(new sp(this, finderImmersiveVideoUIC$onCreate$adapter$2, fakeFeedLoader.getDataList()));
            B3().f429298j.setVisibility(0);
            int i16 = (int) ((getResources().getDisplayMetrics().widthPixels * 9) / 16.0f);
            int i17 = (int) ((getResources().getDisplayMetrics().widthPixels * 3) / 2.0f);
            Iterator<T> it = finderItem.getMediaList().iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                q04 q04Var = (q04) next;
                float f16 = (q04Var.getFloat(5) * 1.0f) / q04Var.getFloat(4);
                do {
                    Object next2 = it.next();
                    q04 q04Var2 = (q04) next2;
                    float f17 = (q04Var2.getFloat(5) * 1.0f) / q04Var2.getFloat(4);
                    if (Float.compare(f16, f17) < 0) {
                        next = next2;
                        f16 = f17;
                    }
                } while (it.hasNext());
            }
            q04 q04Var3 = (q04) next;
            float f18 = (q04Var3.getFloat(5) * 1.0f) / q04Var3.getFloat(4);
            int i18 = getResources().getDisplayMetrics().widthPixels;
            int iB = a4.a.b((int) (i18 * f18), i16, i17);
            int i19 = B3().f429298j.getLayoutParams().height;
            if (f18 <= 1.3333334f) {
                B3().f429293e.setPadding(0, com.tencent.mm.ui.nk.h(getContext()), 0, 0);
                ViewGroup.LayoutParams layoutParams = B3().f429291c.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.topMargin = ((int) getContext().getResources().getDimension(R.dimen.dl)) - com.tencent.mm.ui.nk.h(getContext());
                }
            } else {
                B3().f429293e.setPadding(0, 0, 0, 0);
                ViewGroup.LayoutParams layoutParams3 = B3().f429291c.getLayoutParams();
                FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.topMargin = (int) getContext().getResources().getDimension(R.dimen.dl);
                }
            }
            FrameLayout frameLayout = B3().f429294f;
            AppBarLayout.LayoutParams layoutParams5 = new AppBarLayout.LayoutParams(-1, iB + i19);
            layoutParams5.f25929a = 3;
            frameLayout.setLayoutParams(layoutParams5);
            frameLayout.setMinimumHeight(i19 + i16);
            StringBuilder sb6 = new StringBuilder();
            FinderContact contact = finderItem.getFeedObject().getContact();
            sb6.append(contact != null ? contact.getNickname() : null);
            sb6.append(" mediaHeight=");
            sb6.append(iB);
            sb6.append(" mediaWidth=");
            sb6.append(i18);
            sb6.append(" minHeight=");
            sb6.append(i16);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ImmersiveMediaUIC", sb6.toString(), null);
            B3().f429290b.a(new mp(this));
            sf2.r1 r1Var = (sf2.r1) dl2.t.f214868a.p(finderItem);
            fakeFeedLoader.getDataList().add(r1Var);
            Dispatcher.register$default(fakeFeedLoader, new np(this), false, 2, null);
            com.tencent.mm.plugin.finder.convert.hk hkVarC3 = C3();
            ViewParent parent = B3().f429289a.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(B3().f429289a);
            viewGroup.removeView(B3().f429289a);
            androidx.recyclerview.widget.c2 adapter = D3().getAdapter();
            androidx.recyclerview.widget.h3 h3VarCreateViewHolder = adapter != null ? adapter.createViewHolder(D3(), 4) : null;
            kotlin.jvm.internal.o.e(h3VarCreateViewHolder, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.SimpleViewHolder");
            this.f125587q = (c75.s0) h3VarCreateViewHolder;
            viewGroup.addView(B3().f429289a, iIndexOfChild);
            androidx.recyclerview.widget.c2 adapter2 = D3().getAdapter();
            if (adapter2 != null) {
                c75.s0 s0Var = this.f125587q;
                if (s0Var == null) {
                    kotlin.jvm.internal.o.o("holder");
                    throw null;
                }
                adapter2.bindViewHolder(s0Var, 0);
            }
            FinderMediaLayout finderMediaLayout = (FinderMediaLayout) B3().f429294f.findViewById(R.id.fs6);
            finderMediaLayout.getVideoBanner().setLayoutParams(new FrameLayout.LayoutParams(i18, iB));
            fp fpVar = fp.f126389a;
            c75.s0 s0Var2 = this.f125587q;
            if (s0Var2 == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            Context context2 = s0Var2.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            fpVar.a(context2, r1Var, finderMediaLayout);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            FinderObject feedObject = r1Var.getFeedObject().getFeedObject();
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
            ((fk2.f3) mVarC).se(feedObject, ((MMFinderUI) activity).getA(), null);
            Activity context3 = getContext();
            kotlin.jvm.internal.o.g(context3, "context");
            jz jzVar = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
            if (jzVar != null) {
                long id6 = r1Var.getFeedObject().getFeedObject().getId();
                FinderContact contact2 = r1Var.getFeedObject().getFeedObject().getContact();
                jzVar.f4(id6, contact2 != null ? contact2.getUsername() : null);
            }
            c75.s0 s0Var3 = this.f125587q;
            if (s0Var3 == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            s0Var3.itemView.postDelayed(new qp(hkVarC3, this), 500L);
            androidx.recyclerview.widget.c2 adapter3 = D3().getAdapter();
            if (adapter3 != null) {
                adapter3.registerAdapterDataObserver(new rp(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f125580g.onDead();
        C3().j(D3());
        this.f125584n.onDetach();
        dead();
        dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderItem finderItem = ((oo) zVar.a((AppCompatActivity) context).a(oo.class)).f127309e;
        boolean z16 = false;
        if (finderItem != null && finderItem.getMediaType() == 4) {
            z16 = true;
        }
        if (z16) {
            c75.s0 s0Var = this.f125587q;
            if (s0Var != null) {
                s0Var.itemView.post(new tp(this));
            } else {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$feedDeleteListener$1] */
    public FinderImmersiveVideoUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f125577d = oh5.h.a(new ip(this));
        this.f125578e = oh5.h.a(new lp(this));
        this.f125580g = new FakeFeedLoader();
        final Activity context = getContext();
        this.f125581h = new IListener<FeedPostProgressEvent>(context) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$feedProgressListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((MMFinderUI) context);
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                int i16 = FinderGalleryFragment.B;
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGalleryFragment", sb6.toString(), null);
                this.f125590d.f125580g.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125582i = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new kp(this.f125589d, event));
                return false;
            }
        };
        this.f125583m = oh5.h.a(new jp(this));
        this.f125584n = new up(this, getActivity());
        this.f125585o = oh5.h.a(new xp(this));
        this.f125586p = oh5.h.a(new hp(this));
        this.f125588r = oh5.h.a(new vp(this));
    }
}
