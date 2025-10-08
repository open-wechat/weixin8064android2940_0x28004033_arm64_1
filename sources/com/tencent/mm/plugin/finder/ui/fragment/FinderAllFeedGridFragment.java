package com.tencent.mm.plugin.finder.ui.fragment;

import android.content.Intent;
import bv4.n0;
import cl2.e0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.r;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.a;
import com.tencent.mm.plugin.finder.feed.d;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderMixAllFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.t0;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import ph5.z;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderAllFeedGridFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderBaseGridFeedFragment;", "Lcom/tencent/mm/plugin/finder/feed/d;", "Lcom/tencent/mm/plugin/finder/feed/a;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderAllFeedGridFragment extends FinderBaseGridFeedFragment<d, a> {
    public static final /* synthetic */ int D = 0;
    public IListener A;
    public HashSet B;
    public HashSet C;

    /* renamed from: u, reason: collision with root package name */
    public final int f121562u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f121563v;

    /* renamed from: w, reason: collision with root package name */
    public a f121564w;

    /* renamed from: x, reason: collision with root package name */
    public d f121565x;

    /* renamed from: y, reason: collision with root package name */
    public FinderMixAllFeedLoader f121566y;

    /* renamed from: z, reason: collision with root package name */
    public final int f121567z;

    public FinderAllFeedGridFragment() {
        this(0, 0 == true ? 1 : 0, 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{jz.class, gu.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    public int W() {
        int i16 = this.f121562u;
        return i16 != 100 ? i16 != 102 ? 279 : 351 : r.CTRL_INDEX;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void b0() throws JSONException {
        ArrayList arrayList;
        a aVar = this.f121564w;
        if (aVar == null) {
            o.o("presenter");
            throw null;
        }
        BaseFeedLoader baseFeedLoader = aVar.f103191e;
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
        a aVar = this.f121564w;
        if (aVar != null) {
            return aVar;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public j1 f0() {
        d dVar = this.f121565x;
        if (dVar != null) {
            return dVar;
        }
        o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.cx9;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0131  */
    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j0(android.view.View r20) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.fragment.FinderAllFeedGridFragment.j0(android.view.View):void");
    }

    public final FinderMixAllFeedLoader l0() {
        FinderMixAllFeedLoader finderMixAllFeedLoader = this.f121566y;
        if (finderMixAllFeedLoader != null) {
            return finderMixAllFeedLoader;
        }
        o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IListener iListener = this.A;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        HashSet hashSet = this.B;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                l0().remove(jLongValue, true);
                e0.f24667a.e(jLongValue, 2);
                if (l0().getSize() == 0) {
                    d dVar = this.f121565x;
                    if (dVar == null) {
                        o.o("viewCallback");
                        throw null;
                    }
                    dVar.O();
                }
            }
        }
        HashSet hashSet2 = this.C;
        if (hashSet2 != null) {
            Iterator it5 = hashSet2.iterator();
            while (it5.hasNext()) {
                long jLongValue2 = ((Number) it5.next()).longValue();
                l0().remove(jLongValue2, true);
                e0.f24667a.e(jLongValue2, 10);
                if (l0().getSize() == 0) {
                    d dVar2 = this.f121565x;
                    if (dVar2 == null) {
                        o.o("viewCallback");
                        throw null;
                    }
                    dVar2.O();
                }
            }
        }
        HashSet hashSet3 = this.B;
        if (hashSet3 != null) {
            hashSet3.clear();
        }
        HashSet hashSet4 = this.C;
        if (hashSet4 != null) {
            hashSet4.clear();
        }
    }

    public FinderAllFeedGridFragment(int i16, boolean z16) {
        this.f121562u = i16;
        this.f121563v = z16;
        this.f121567z = 2;
        this.f121580p = i16;
    }

    public /* synthetic */ FinderAllFeedGridFragment(int i16, boolean z16, int i17, i iVar) {
        this((i17 & 1) != 0 ? 10001 : i16, (i17 & 2) != 0 ? false : z16);
    }
}
