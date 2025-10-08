package com.tencent.mm.plugin.finder.ui.fragment;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import cl2.e0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.id;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.jd;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderLikedFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.m0;
import com.tencent.mm.plugin.finder.feed.t0;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import j42.q0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import ph5.z;
import tl2.t;
import tl2.u;
import tl2.v;
import tl2.w;
import tl2.x;
import tl2.y;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderLikeFeedGridFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderBaseGridFeedFragment;", "Lcom/tencent/mm/plugin/finder/feed/jd;", "Lcom/tencent/mm/plugin/finder/feed/id;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLikeFeedGridFragment extends FinderBaseGridFeedFragment<jd, id> {

    /* renamed from: u */
    public id f121587u;

    /* renamed from: v */
    public jd f121588v;

    /* renamed from: w */
    public FinderLikedFeedLoader f121589w;

    /* renamed from: x */
    public final int f121590x = 2;

    /* renamed from: y */
    public IListener f121591y;

    /* renamed from: z */
    public HashSet f121592z;

    public FinderLikeFeedGridFragment() {
        this.f121580p = 102;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, gu.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 35;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void b0() throws JSONException {
        ArrayList arrayList;
        id idVar = this.f121587u;
        if (idVar == null) {
            o.o("presenter");
            throw null;
        }
        BaseFeedLoader baseFeedLoader = idVar.f103191e;
        FinderFavFeedLoader finderFavFeedLoader = baseFeedLoader instanceof FinderFavFeedLoader ? (FinderFavFeedLoader) baseFeedLoader : null;
        if (finderFavFeedLoader == null || (arrayList = finderFavFeedLoader.f101548n) == null) {
            arrayList = new ArrayList();
        }
        Intent intent = new Intent();
        fz.e(jz.f126821y1, d0(), intent, 0L, null, 0, 0, false, 0, 252, null);
        ((j0) n0.c(j0.class)).Fd(d0(), intent, 7, arrayList);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public t0 e0() {
        id idVar = this.f121587u;
        if (idVar != null) {
            return idVar;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public j1 f0() {
        jd jdVar = this.f121588v;
        if (jdVar != null) {
            return jdVar;
        }
        o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.aky;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public void j0(View view) throws Resources.NotFoundException {
        o.g(view, "view");
        this.f121592z = new HashSet();
        k0(0);
        m0 m0Var = m0.f102165s;
        MMActivity activity = d0();
        o.g(activity, "activity");
        FinderLikedFeedLoader finderLikedFeedLoader = new FinderLikedFeedLoader(false, m0Var, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
        finderLikedFeedLoader.setInitDone(new t(this));
        finderLikedFeedLoader.f101617g = new u(this, finderLikedFeedLoader);
        finderLikedFeedLoader.f101618h = new v(this, finderLikedFeedLoader);
        this.f121589w = finderLikedFeedLoader;
        MMActivity mMActivityD0 = d0();
        int i16 = this.f121590x;
        MMActivity mMActivityD02 = d0();
        MMFinderUI mMFinderUI = mMActivityD02 instanceof MMFinderUI ? (MMFinderUI) mMActivityD02 : null;
        this.f121587u = new id(mMActivityD0, this, i16, mMFinderUI != null ? mMFinderUI.getA() : 0, l0());
        MMActivity mMActivityD03 = d0();
        int i17 = this.f121590x;
        MMActivity mMActivityD04 = d0();
        MMFinderUI mMFinderUI2 = mMActivityD04 instanceof MMFinderUI ? (MMFinderUI) mMActivityD04 : null;
        w wVar = new w(this, view, mMActivityD03, i17, mMFinderUI2 != null ? mMFinderUI2.getA() : 0);
        this.f121588v = wVar;
        id idVar = this.f121587u;
        if (idVar == null) {
            o.o("presenter");
            throw null;
        }
        wVar.N(idVar);
        TextView textView = (TextView) view.findViewById(R.id.dft);
        if (textView != null) {
            textView.setText(d0().getString(R.string.mhy));
        }
        final b0 b0Var = b0.f50648d;
        IListener<FeedUpdateEvent> iListener = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.ui.fragment.FinderLikeFeedGridFragment$initOnCreate$3
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                o.g(event, "event");
                ah0.v.V(new x(event, this.f121593d));
                return true;
            }
        };
        this.f121591y = iListener;
        iListener.alive();
        d0().addIconOptionMenu(0, R.string.d10, R.raw.icons_outlined_search, new y(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public void k0(int i16) throws Resources.NotFoundException {
        if (i16 > 0) {
            int dimension = (int) getResources().getDimension(R.dimen.cz);
            String string = d0().getResources().getString(R.string.d1k, String.valueOf(i16));
            o.f(string, "getString(...)");
            d0().setMMTitle(q0.i(string, d0(), '#', R.raw.icons_filled_channels_like_bold, R.color.FG_0, dimension, dimension));
        } else {
            int dimension2 = (int) getResources().getDimension(R.dimen.cz);
            String string2 = d0().getResources().getString(R.string.d1l);
            o.f(string2, "getString(...)");
            d0().setMMTitle(q0.i(string2, d0(), '#', R.raw.icons_filled_channels_like_bold, R.color.FG_0, dimension2, dimension2));
        }
        TextView mMTitleView = d0().getMMTitleView();
        if (mMTitleView != null) {
            mMTitleView.setContentDescription(d0().getString(R.string.eqr));
        }
        super.k0(i16);
    }

    public final FinderLikedFeedLoader l0() {
        FinderLikedFeedLoader finderLikedFeedLoader = this.f121589w;
        if (finderLikedFeedLoader != null) {
            return finderLikedFeedLoader;
        }
        o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        IListener iListener = this.f121591y;
        if (iListener != null) {
            iListener.dead();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() throws Resources.NotFoundException {
        super.onResume();
        HashSet hashSet = this.f121592z;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                l0().remove(jLongValue, true);
                e0.f24667a.e(jLongValue, 2);
                if (l0().getSize() == 0) {
                    jd jdVar = this.f121588v;
                    if (jdVar == null) {
                        o.o("viewCallback");
                        throw null;
                    }
                    jdVar.O();
                }
            }
        }
        k0(l0().f101615e);
    }
}
