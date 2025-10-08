package com.tencent.mm.plugin.finder.ui.fragment;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import cl2.e0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.j7;
import com.tencent.mm.plugin.finder.feed.m7;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.t0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import dl2.c0;
import ie0.a;
import j42.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import np2.c;
import o32.g;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import oh5.n;
import org.json.JSONException;
import ph5.z;
import tl2.h;
import tl2.i;
import tl2.j;
import tl2.k;
import tl2.m;
import wq4.nd2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderFavFeedFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderBaseGridFeedFragment;", "Lcom/tencent/mm/plugin/finder/feed/m7;", "Lcom/tencent/mm/plugin/finder/feed/j7;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFavFeedFragment extends FinderBaseGridFeedFragment<m7, j7> {
    public boolean A;

    /* renamed from: u */
    public j7 f121570u;

    /* renamed from: v */
    public m7 f121571v;

    /* renamed from: w */
    public FinderFavFeedLoader f121572w;

    /* renamed from: x */
    public final int f121573x = 2;

    /* renamed from: y */
    public IListener f121574y;

    /* renamed from: z */
    public HashSet f121575z;

    public FinderFavFeedFragment() {
        this.f121580p = 100;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, gu.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        a20 a20Var = a20.f118939a;
        return ((Boolean) ((g) ((n) a20.B6).getValue()).p()).booleanValue() ? 163 : 24;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void b0() throws JSONException {
        ArrayList arrayList;
        j7 j7Var = this.f121570u;
        if (j7Var == null) {
            o.o("presenter");
            throw null;
        }
        BaseFeedLoader baseFeedLoader = j7Var.f103191e;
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
        j7 j7Var = this.f121570u;
        if (j7Var != null) {
            return j7Var;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public j1 f0() {
        m7 m7Var = this.f121571v;
        if (m7Var != null) {
            return m7Var;
        }
        o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.agx;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public void j0(View view) {
        o.g(view, "view");
        this.f121575z = new HashSet();
        k0(0);
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        String strE = c.e(context);
        MMActivity activity = d0();
        o.g(activity, "activity");
        FinderFavFeedLoader finderFavFeedLoader = new FinderFavFeedLoader(strE, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3(), false);
        finderFavFeedLoader.setInitDone(new tl2.g(this, finderFavFeedLoader));
        finderFavFeedLoader.f101543f = new h(this);
        this.f121572w = finderFavFeedLoader;
        MMActivity mMActivityD0 = d0();
        int i16 = this.f121573x;
        MMActivity mMActivityD02 = d0();
        MMFinderUI mMFinderUI = mMActivityD02 instanceof MMFinderUI ? (MMFinderUI) mMActivityD02 : null;
        this.f121570u = new j7(mMActivityD0, this, i16, mMFinderUI != null ? mMFinderUI.getA() : 0, l0());
        MMActivity mMActivityD03 = d0();
        int i17 = this.f121573x;
        MMActivity mMActivityD04 = d0();
        MMFinderUI mMFinderUI2 = mMActivityD04 instanceof MMFinderUI ? (MMFinderUI) mMActivityD04 : null;
        i iVar = new i(this, view, mMActivityD03, i17, mMFinderUI2 != null ? mMFinderUI2.getA() : 0);
        this.f121571v = iVar;
        j7 j7Var = this.f121570u;
        if (j7Var == null) {
            o.o("presenter");
            throw null;
        }
        iVar.N(j7Var);
        final b0 b0Var = b0.f50648d;
        IListener<FeedUpdateEvent> iListener = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment$initOnCreate$3
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                o.g(event, "event");
                v.V(new j(event, this.f121576d));
                return true;
            }
        };
        this.f121574y = iListener;
        iListener.alive();
        d0().addIconOptionMenu(0, R.string.d10, R.raw.icons_outlined_search, new k(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public void k0(int i16) {
        String string;
        nd2 nd2VarA = c0.f214813a.a("FinderObjectDynamicImageKey_FinderFavOffBoldIcon");
        if (nd2VarA == null || (string = nd2VarA.getString(1)) == null) {
            string = "";
        }
        String string2 = i16 > 0 ? d0().getString(R.string.cuq, Integer.valueOf(i16)) : d0().getString(R.string.cuo);
        o.d(string2);
        if (x8.K0(string)) {
            int dimension = (int) d0().getResources().getDimension(R.dimen.cz);
            d0().setMMTitle(q0.i(string2, d0(), '#', R.raw.icons_outlined_star_new_bold, R.color.FG_0, dimension, dimension));
        } else {
            p1 p1Var = p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new z3(string, f40.f119621e), p1Var.h(o1.B));
            m mVar = new m(this, string2);
            cVarB.getClass();
            cVarB.f247285d = mVar;
            cVarB.a();
        }
        TextView mMTitleView = d0().getMMTitleView();
        if (mMTitleView != null) {
            mMTitleView.setContentDescription(d0().getString(R.string.cur));
        }
        super.k0(i16);
    }

    public final FinderFavFeedLoader l0() {
        FinderFavFeedLoader finderFavFeedLoader = this.f121572w;
        if (finderFavFeedLoader != null) {
            return finderFavFeedLoader;
        }
        o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        IListener iListener = this.f121574y;
        if (iListener != null) {
            iListener.dead();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        HashSet hashSet = this.f121575z;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                l0().remove(jLongValue, true);
                e0.f24667a.e(jLongValue, 10);
                if (l0().getSize() == 0) {
                    m7 m7Var = this.f121571v;
                    if (m7Var == null) {
                        o.o("viewCallback");
                        throw null;
                    }
                    m7Var.O();
                    m7 m7Var2 = this.f121571v;
                    if (m7Var2 == null) {
                        o.o("viewCallback");
                        throw null;
                    }
                    View f200111x = m7Var2.f101166n.getF200111x();
                    if (f200111x != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(4);
                        Collections.reverse(arrayList);
                        a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fragment/FinderFavFeedFragment", "checkEmptyOnUnFav", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                        a.f(f200111x, "com/tencent/mm/plugin/finder/ui/fragment/FinderFavFeedFragment", "checkEmptyOnUnFav", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
        }
        HashSet hashSet2 = this.f121575z;
        if ((hashSet2 != null ? hashSet2.size() : 0) > 0) {
            m7 m7Var3 = this.f121571v;
            if (m7Var3 == null) {
                o.o("viewCallback");
                throw null;
            }
            m7Var3.Q();
        }
        k0(l0().f101544g);
        if (this.A) {
            m7 m7Var4 = this.f121571v;
            if (m7Var4 != null) {
                m7Var4.Q();
            } else {
                o.o("viewCallback");
                throw null;
            }
        }
    }
}
