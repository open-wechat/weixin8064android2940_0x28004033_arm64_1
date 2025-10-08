package com.tencent.mm.plugin.finder.nearby.live.square.find;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kg2.a;
import kg2.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.kc;
import qh2.x;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageFragment;", "Lcom/tencent/mm/plugin/finder/nearby/live/square/NearbyLiveSquareFragment;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveFindPageFragment extends NearbyLiveSquareFragment {

    /* renamed from: s, reason: collision with root package name */
    public long f114593s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f114594t = true;

    @Override // com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment, com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    /* renamed from: Z */
    public String getF114602t() {
        return "8001";
    }

    @Override // com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment, com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        j1.u().d().x(y2.USERINFO_FINDER_ENTER_FINDER_LIVE_SQUARE_LONG_SYNC, Long.valueOf(kc.c()));
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (getActivity() instanceof MMFinderUI) {
            FragmentActivity activity = getActivity();
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
            View viewFindViewById = ((MMFinderUI) activity).findViewById(R.id.f_h);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new a(this));
            }
            FragmentActivity activity2 = getActivity();
            o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
            TextView textView = (TextView) ((MMFinderUI) activity2).findViewById(R.id.k6f);
            if (textView != null) {
                textView.setTextSize(1, 15.0f);
            }
            FragmentActivity activity3 = getActivity();
            o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
            View viewFindViewById2 = ((MMFinderUI) activity3).findViewById(R.id.fnn);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new b(this));
            }
            FragmentActivity activity4 = getActivity();
            o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
            View viewFindViewById3 = ((MMFinderUI) activity4).findViewById(R.id.f_h);
            if (viewFindViewById3 != null) {
                ((kq1.a) ((v) n0.c(v.class))).pe(viewFindViewById3, "live_tab_page_start_live");
                ((kq1.a) ((v) n0.c(v.class))).ae(viewFindViewById3, 40, 25388);
            }
        }
        return viewOnCreateView;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        j1.u().d().x(y2.USERINFO_FINDER_EXIT_FINDER_LIVE_SQUARE_LONG_SYNC, Long.valueOf(kc.c()));
    }

    @Override // com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (getActivity() != null) {
            hg2.a.f261455a.c(((NearbyLiveSquareUIC) N(NearbyLiveSquareUIC.class)).C3());
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment, com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m2.j("NearbyLiveSquareFragment", "onResume() isFirstOnResume:" + this.f114594t, null);
        x xVar = x.f337126a;
        x.f337129d = kc.c();
        if (!this.f114594t && getActivity() != null) {
            hg2.a.f261455a.b(((NearbyLiveSquareUIC) N(NearbyLiveSquareUIC.class)).C3());
        }
        this.f114594t = false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        T();
    }
}
