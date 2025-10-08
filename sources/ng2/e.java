package ng2;

import android.content.Intent;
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
import com.tencent.mm.protobuf.g;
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
public final class e extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public i52 f311139d;

    /* renamed from: e, reason: collision with root package name */
    public c f311140e;

    /* renamed from: f, reason: collision with root package name */
    public f f311141f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f311142g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Fragment fragment) {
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
        f fVar = this.f311141f;
        if (fVar != null) {
            fVar.f15612w.onChanged();
        } else {
            o.o("liveFriendsCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String string;
        i52 i52Var;
        al2 al2VarJ3;
        byte[] byteArray;
        Bundle arguments = getArguments();
        this.f311142g = arguments != null && arguments.getInt("key_use_dark_style", 1) == 1;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("key_by_pass")) == null) {
            string = "";
        }
        String str = string;
        Intent intent = getContext().getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("nearby_live_target_square_page_params_buffer_key") : null;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (byteArray = arguments3.getByteArray("nearby_live_square_tab_info_key")) == null) {
            i52Var = null;
        } else {
            com.tencent.mm.protobuf.f from = new i52().parseFrom(byteArray);
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveTabInfo");
            i52Var = (i52) from;
        }
        this.f311139d = i52Var;
        Bundle arguments4 = getArguments();
        boolean z16 = arguments4 != null ? arguments4.getBoolean("nearby_live_target_auto_refresh_params_key", false) : false;
        Bundle arguments5 = getArguments();
        byte[] byteArray2 = arguments5 != null ? arguments5.getByteArray("nearby_live_target_last_buffer_params_key") : null;
        StringBuilder sb6 = new StringBuilder("onCreate(), tab:");
        i52 i52Var2 = this.f311139d;
        sb6.append(i52Var2 != null ? i52Var2.getString(1) : null);
        sb6.append(" targetPageForceRefreshFlag:");
        sb6.append(z16);
        sb6.append(" targetTabPageLastBuffer:");
        sb6.append(byteArray2);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        m2.j("NearbyLiveSquareTabUIC", "onCreate(), jump_navlive_buffer_encode:" + stringExtra, null);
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
        this.f311140e = new c((MMActivity) activity2, fragment2, al2VarJ3, this.f311139d, str, stringExtra);
        AppCompatActivity activity3 = getActivity();
        o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity3;
        Fragment fragment3 = getFragment();
        o.e(fragment3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment");
        AbsNearByFragment absNearByFragment = (AbsNearByFragment) fragment3;
        c cVar = this.f311140e;
        if (cVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        f fVar = new f(mMActivity, absNearByFragment, cVar, getRootView(), this.f311142g, this.f311139d);
        this.f311141f = fVar;
        c cVar2 = this.f311140e;
        if (cVar2 != null) {
            cVar2.M(fVar, z16, byteArray2 != null ? new g(byteArray2, 0, byteArray2.length) : null);
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        StringBuilder sb6 = new StringBuilder("onDestroy() tab:");
        i52 i52Var = this.f311139d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        c cVar = this.f311140e;
        if (cVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        cVar.R();
        c cVar2 = this.f311140e;
        if (cVar2 != null) {
            cVar2.onDetach();
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        StringBuilder sb6 = new StringBuilder("onPause() tab:");
        i52 i52Var = this.f311139d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        c cVar = this.f311140e;
        if (cVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        cVar.Y();
        h0 h0Var = (h0) n0.c(h0.class);
        f fVar = this.f311141f;
        if (fVar != null) {
            h0Var.Jb(fVar.e(), u1.f434586f, "80", w.f434644f, ((h0) n0.c(h0.class)).f433918e, ((h0) n0.c(h0.class)).f433918e);
        } else {
            o.o("liveFriendsCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        c cVar = this.f311140e;
        if (cVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        m2.j("Finder.NearbyLivePresenter", "onRequestPermissionsResult requestCode:" + i16 + " grantResults[0]:" + grantResults[0], null);
        if (i16 == 79 || i16 == 153) {
            if (grantResults[0] == 0) {
                cVar.k();
            } else {
                m2.j("Finder.NearbyLivePresenter", "onRequestPermissionsResult return for grant.", null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        StringBuilder sb6 = new StringBuilder("onResume() tab:");
        i52 i52Var = this.f311139d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        c cVar = this.f311140e;
        if (cVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        cVar.V();
        h0 h0Var = (h0) n0.c(h0.class);
        f fVar = this.f311141f;
        if (fVar != null) {
            h0Var.Jb(fVar.e(), u1.f434586f, "80", w.f434643e, ((h0) n0.c(h0.class)).f433918e, ((h0) n0.c(h0.class)).f433918e);
        } else {
            o.o("liveFriendsCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        StringBuilder sb6 = new StringBuilder("onStart() tab:");
        i52 i52Var = this.f311139d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        StringBuilder sb6 = new StringBuilder("onStop() tab:");
        i52 i52Var = this.f311139d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() throws JSONException {
        FragmentActivity activity;
        super.onUserVisibleFocused();
        StringBuilder sb6 = new StringBuilder("onUserVisibleFocused() tab:");
        i52 i52Var = this.f311139d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        u uVar = u.f207372a;
        ((FinderVideoRecycler) uVar.e(w6.class).a(FinderVideoRecycler.class)).N3(d.f311138d);
        c cVar = this.f311140e;
        if (cVar == null) {
            o.o("liveFriendsPresenter");
            throw null;
        }
        cVar.b0();
        Fragment fragment = getFragment();
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        f fVar = this.f311141f;
        if (fVar == null) {
            o.o("liveFriendsCallback");
            throw null;
        }
        WxRecyclerView wxRecyclerViewE = fVar.e();
        if (!(wxRecyclerViewE instanceof WxRecyclerView)) {
            wxRecyclerViewE = null;
        }
        f fVar2 = this.f311141f;
        if (fVar2 == null) {
            o.o("liveFriendsCallback");
            throw null;
        }
        WxRecyclerView wxRecyclerViewE2 = fVar2.e();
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
        i52 i52Var = this.f311139d;
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        m2.j("NearbyLiveSquareTabUIC", sb6.toString(), null);
        c cVar = this.f311140e;
        if (cVar != null) {
            cVar.d0();
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }
}
