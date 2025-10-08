package eg2;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.u;
import d05.z;
import dz0.w6;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import rg2.t2;
import wq4.al2;
import wq4.i52;
import yc2.h0;
import yc2.u1;
import yc2.w;

/* loaded from: classes9.dex */
public final class d extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public i52 f221193d;

    /* renamed from: e, reason: collision with root package name */
    public a f221194e;

    /* renamed from: f, reason: collision with root package name */
    public b f221195f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.c77;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        b bVar = this.f221195f;
        if (bVar != null) {
            bVar.f15612w.onChanged();
        } else {
            o.o("liveFriendsCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        al2 al2VarJ3;
        i52 i52Var = new i52();
        this.f221193d = i52Var;
        i52Var.set(1, "\u540c\u57ce\u76f4\u64ad");
        i52 i52Var2 = this.f221193d;
        if (i52Var2 != null) {
            i52Var2.set(0, 88889);
        }
        StringBuilder sb6 = new StringBuilder("onCreate(), tab:");
        i52 i52Var3 = this.f221193d;
        sb6.append(i52Var3 != null ? i52Var3.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        sh2.a aVar = sh2.d.f356473a;
        sh2.d.f356473a.c("livePageOnCreate");
        Fragment fragment = getFragment();
        if (fragment != null) {
            al2VarJ3 = ((jz) z.f207384a.b(fragment).a(jz.class)).J3();
        } else {
            AppCompatActivity activity = getActivity();
            o.g(activity, "activity");
            al2VarJ3 = ((jz) z.f207384a.a(activity).a(jz.class)).J3();
        }
        AppCompatActivity activity2 = getActivity();
        o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        Fragment fragment2 = getFragment();
        o.d(fragment2);
        this.f221194e = new a((MMActivity) activity2, fragment2, al2VarJ3, this.f221193d);
        AppCompatActivity activity3 = getActivity();
        o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity3;
        Fragment fragment3 = getFragment();
        o.e(fragment3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment");
        AbsNearByFragment absNearByFragment = (AbsNearByFragment) fragment3;
        a aVar2 = this.f221194e;
        if (aVar2 == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        b bVar = new b(mMActivity, absNearByFragment, aVar2, getRootView(), false, this.f221193d);
        this.f221195f = bVar;
        a aVar3 = this.f221194e;
        if (aVar3 != null) {
            aVar3.M(bVar, false, null);
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        StringBuilder sb6 = new StringBuilder("onDestroy() tab:");
        i52 i52Var = this.f221193d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        a aVar = this.f221194e;
        if (aVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        aVar.R();
        a aVar2 = this.f221194e;
        if (aVar2 != null) {
            aVar2.onDetach();
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        a aVar = this.f221194e;
        if (aVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        aVar.Y();
        h0 h0Var = (h0) n0.c(h0.class);
        b bVar = this.f221195f;
        if (bVar != null) {
            h0Var.Jb(bVar.e(), u1.f434586f, "80", w.f434644f, ((h0) n0.c(h0.class)).f433918e, ((h0) n0.c(h0.class)).f433918e);
        } else {
            o.o("liveFriendsCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        h0 h0Var = (h0) n0.c(h0.class);
        b bVar = this.f221195f;
        if (bVar != null) {
            h0Var.Jb(bVar.e(), u1.f434586f, "80", w.f434643e, ((h0) n0.c(h0.class)).f433918e, ((h0) n0.c(h0.class)).f433918e);
        } else {
            o.o("liveFriendsCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() throws JSONException {
        super.onStart();
        StringBuilder sb6 = new StringBuilder("onStart() tab:");
        i52 i52Var = this.f221193d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        a aVar = this.f221194e;
        if (aVar != null) {
            aVar.V();
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        StringBuilder sb6 = new StringBuilder("onStop() tab:");
        i52 i52Var = this.f221193d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() throws JSONException {
        FragmentActivity activity;
        super.onUserVisibleFocused();
        StringBuilder sb6 = new StringBuilder("onUserVisibleFocused() tab:");
        i52 i52Var = this.f221193d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        u uVar = u.f207372a;
        ((FinderVideoRecycler) uVar.e(w6.class).a(FinderVideoRecycler.class)).N3(c.f221192d);
        a aVar = this.f221194e;
        if (aVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        aVar.b0();
        Fragment fragment = getFragment();
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        b bVar = this.f221195f;
        if (bVar == null) {
            o.o("liveFriendsCallback");
            throw null;
        }
        WxRecyclerView wxRecyclerViewE = bVar.e();
        if (!(wxRecyclerViewE instanceof WxRecyclerView)) {
            wxRecyclerViewE = null;
        }
        b bVar2 = this.f221195f;
        if (bVar2 == null) {
            o.o("liveFriendsCallback");
            throw null;
        }
        WxRecyclerView wxRecyclerViewE2 = bVar2.e();
        Object adapter = wxRecyclerViewE2 != null ? wxRecyclerViewE2.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerViewE == null || wxRecyclerAdapter == null) {
            return;
        }
        ((t2) uVar.b(activity).a(t2.class)).E3(wxRecyclerViewE, wxRecyclerAdapter);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        StringBuilder sb6 = new StringBuilder("onUserVisibleUnFocused() tab:");
        i52 i52Var = this.f221193d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        a aVar = this.f221194e;
        if (aVar != null) {
            aVar.d0();
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }
}
