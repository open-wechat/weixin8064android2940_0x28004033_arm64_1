package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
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
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import wq4.q04;

/* loaded from: classes2.dex */
public final class FinderImmersiveImageUIC extends UIComponent {

    /* renamed from: d */
    public final oh5.g f125564d;

    /* renamed from: e */
    public final oh5.g f125565e;

    /* renamed from: f */
    public final FakeFeedLoader f125566f;

    /* renamed from: g */
    public final FinderImmersiveImageUIC$feedProgressListener$1 f125567g;

    /* renamed from: h */
    public final FinderImmersiveImageUIC$feedDeleteListener$1 f125568h;

    /* renamed from: i */
    public final bp f125569i;

    /* renamed from: m */
    public final oh5.g f125570m;

    /* renamed from: n */
    public final oh5.g f125571n;

    /* renamed from: o */
    public final oh5.g f125572o;

    /* renamed from: p */
    public c75.s0 f125573p;

    /* renamed from: q */
    public final oh5.g f125574q;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/finder/viewmodel/component/FinderImmersiveImageUIC$FakeFeedLoader", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public final class FakeFeedLoader extends BaseFinderFeedLoader {
        public FakeFeedLoader() {
            super(null, 1, null);
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
        public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
            return new po();
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
        public boolean isObservePostEvent() {
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$feedDeleteListener$1] */
    public FinderImmersiveImageUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125564d = oh5.h.a(new ro(this));
        this.f125565e = oh5.h.a(new uo(this));
        this.f125566f = new FakeFeedLoader();
        final Activity context = getContext();
        this.f125567g = new IListener<FeedPostProgressEvent>(context) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$feedProgressListener$1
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
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ImmersiveMediaUIC", sb6.toString(), null);
                FinderImmersiveImageUIC.FakeFeedLoader fakeFeedLoader = this.f125576d.f125566f;
                FinderImmersiveImageUIC.FakeFeedLoader fakeFeedLoader2 = fakeFeedLoader instanceof FinderImmersiveImageUIC.FakeFeedLoader ? fakeFeedLoader : null;
                if (fakeFeedLoader2 == null) {
                    return true;
                }
                fakeFeedLoader2.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125568h = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new to(this.f125575d, event));
                return false;
            }
        };
        this.f125569i = new bp(getActivity());
        this.f125570m = oh5.h.a(new ep(this));
        this.f125571n = oh5.h.a(new qo(this));
        this.f125572o = oh5.h.a(new so(this));
        this.f125574q = oh5.h.a(new cp(this));
    }

    public final y32.r B3() {
        return (y32.r) this.f125564d.getValue();
    }

    public final com.tencent.mm.plugin.finder.convert.dk C3() {
        return (com.tencent.mm.plugin.finder.convert.dk) this.f125572o.getValue();
    }

    public final RecyclerView D3() {
        return (RecyclerView) this.f125574q.getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderItem finderItem = ((oo) zVar.a((AppCompatActivity) context).a(oo.class)).f127309e;
        if (finderItem != null && finderItem.getMediaType() == 2) {
            this.f125569i.M((dp) ((oh5.n) this.f125570m).getValue());
            alive();
            alive();
            FinderImmersiveImageUIC$onCreate$adapter$2 finderImmersiveImageUIC$onCreate$adapter$2 = new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$onCreate$adapter$2
                public FinderImmersiveImageUIC$onCreate$adapter$2() {
                }

                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return this.this$0.C3();
                }
            };
            FakeFeedLoader fakeFeedLoader = this.f125566f;
            D3().setAdapter(new zo(this, finderImmersiveImageUIC$onCreate$adapter$2, fakeFeedLoader.getDataList()));
            B3().f429298j.setVisibility(8);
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
                    if (Float.compare(f16, f17) > 0) {
                        next = next2;
                        f16 = f17;
                    }
                } while (it.hasNext());
            }
            q04 q04Var3 = (q04) next;
            float f18 = (q04Var3.getFloat(5) * 1.0f) / q04Var3.getFloat(4);
            int i18 = getResources().getDisplayMetrics().widthPixels;
            int iB = a4.a.b((int) (i18 * f18), i16, i17);
            FrameLayout mediaContainer = B3().f429294f;
            kotlin.jvm.internal.o.f(mediaContainer, "mediaContainer");
            mediaContainer.setLayoutParams(new FrameLayout.LayoutParams(i18, iB));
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
            AppBarLayout.LayoutParams layoutParams5 = new AppBarLayout.LayoutParams(-1, iB);
            layoutParams5.f25929a = 3;
            frameLayout.setLayoutParams(layoutParams5);
            frameLayout.setMinimumHeight(i16);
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
            AbstractCollection dataList = fakeFeedLoader.getDataList();
            oh5.g gVar = this.f125571n;
            dataList.add((sf2.c1) ((oh5.n) gVar).getValue());
            Dispatcher.register$default(fakeFeedLoader, new vo(this), false, 2, null);
            androidx.recyclerview.widget.c2 adapter = D3().getAdapter();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(new wo(this));
            }
            com.tencent.mm.plugin.finder.convert.dk dkVarC3 = C3();
            ViewParent parent = B3().f429289a.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(B3().f429289a);
            viewGroup.removeView(B3().f429289a);
            androidx.recyclerview.widget.c2 adapter2 = D3().getAdapter();
            androidx.recyclerview.widget.h3 h3VarCreateViewHolder = adapter2 != null ? adapter2.createViewHolder(D3(), 2) : null;
            kotlin.jvm.internal.o.e(h3VarCreateViewHolder, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.SimpleViewHolder");
            this.f125573p = (c75.s0) h3VarCreateViewHolder;
            viewGroup.addView(B3().f429289a, iIndexOfChild);
            FinderMediaLayout finderMediaLayout = (FinderMediaLayout) mediaContainer.findViewById(R.id.fs6);
            finderMediaLayout.getImageBanner().setLayoutParams(new FrameLayout.LayoutParams(i18, iB));
            androidx.recyclerview.widget.c2 adapter3 = D3().getAdapter();
            if (adapter3 != null) {
                c75.s0 s0Var = this.f125573p;
                if (s0Var == null) {
                    kotlin.jvm.internal.o.o("holder");
                    throw null;
                }
                adapter3.bindViewHolder(s0Var, 0);
            }
            fp fpVar = fp.f126389a;
            c75.s0 s0Var2 = this.f125573p;
            if (s0Var2 == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            Context context2 = s0Var2.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            fpVar.a(context2, (sf2.c1) ((oh5.n) gVar).getValue(), finderMediaLayout);
            c75.s0 s0Var3 = this.f125573p;
            if (s0Var3 == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            s0Var3.itemView.postDelayed(new xo(dkVarC3, this), 500L);
            B3().f429290b.a(new yo(finderMediaLayout));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f125566f.onDead();
        C3().j(D3());
        this.f125569i.onDetach();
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
        if (finderItem != null && finderItem.getMediaType() == 2) {
            z16 = true;
        }
        if (z16) {
            c75.s0 s0Var = this.f125573p;
            if (s0Var != null) {
                s0Var.itemView.post(new ap(this));
            } else {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$feedDeleteListener$1] */
    public FinderImmersiveImageUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f125564d = oh5.h.a(new ro(this));
        this.f125565e = oh5.h.a(new uo(this));
        this.f125566f = new FakeFeedLoader();
        final Activity context = getContext();
        this.f125567g = new IListener<FeedPostProgressEvent>(context) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$feedProgressListener$1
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
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ImmersiveMediaUIC", sb6.toString(), null);
                FinderImmersiveImageUIC.FakeFeedLoader fakeFeedLoader = this.f125576d.f125566f;
                FinderImmersiveImageUIC.FakeFeedLoader fakeFeedLoader2 = fakeFeedLoader instanceof FinderImmersiveImageUIC.FakeFeedLoader ? fakeFeedLoader : null;
                if (fakeFeedLoader2 == null) {
                    return true;
                }
                fakeFeedLoader2.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125568h = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new to(this.f125575d, event));
                return false;
            }
        };
        this.f125569i = new bp(getActivity());
        this.f125570m = oh5.h.a(new ep(this));
        this.f125571n = oh5.h.a(new qo(this));
        this.f125572o = oh5.h.a(new so(this));
        this.f125574q = oh5.h.a(new cp(this));
    }
}
