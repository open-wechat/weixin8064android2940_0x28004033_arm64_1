package y62;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class k0 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public boolean f431064m;

    /* renamed from: n, reason: collision with root package name */
    public androidx.lifecycle.k0 f431065n;

    /* renamed from: o, reason: collision with root package name */
    public RelativeLayout f431066o;

    /* renamed from: p, reason: collision with root package name */
    public MMSwitchBtn f431067p;

    /* renamed from: q, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431068q;

    /* renamed from: r, reason: collision with root package name */
    public int f431069r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3() {
        RelativeLayout relativeLayout = this.f431066o;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
            relativeLayout.animate().translationY(com.tencent.mm.ui.nk.b(relativeLayout.getContext()).y).setDuration(200L).start();
            relativeLayout.postDelayed(new h0(relativeLayout), 200L);
        }
    }

    public final void O3(int i16, int i17) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (i17 != -1) {
            jSONObject.put("beaut_type", i17);
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        boolean z16 = false;
        if (v0Var != null && v0Var.W4()) {
            z16 = true;
        }
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.C1, jSONObject.toString(), null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf((pp2.qa) mVarC2, 41L, jSONObject.toString(), null, 4, null);
        }
        StringBuilder sb6 = new StringBuilder("#reportAnchorSkinSeg living=");
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        sb6.append(v0Var2 != null ? Boolean.valueOf(v0Var2.W4()) : null);
        sb6.append(' ');
        sb6.append(jSONObject);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorSkinSegSettingDialogController", sb6.toString(), null);
    }

    public final void P3(int i16) {
        androidx.lifecycle.j0 j0VarK4;
        Boolean bool = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorSkinSegSettingDialogController", "#initView", null);
        if (this.f431064m) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorSkinSegSettingDialogController", "#initView was init. Return", null);
        } else {
            RelativeLayout relativeLayout = (RelativeLayout) G3(R.id.etm, R.id.emy);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                md2.k4 k4Var = md2.k4.f304092a;
                Context context = relativeLayout.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (k4Var.Z1(context)) {
                    View viewFindViewById = relativeLayout.findViewById(R.id.emx);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    layoutParams.width = com.tencent.mm.ui.nk.b(viewFindViewById.getContext()).y;
                    viewFindViewById.setLayoutParams(layoutParams);
                }
                relativeLayout.setOnClickListener(new c0(this));
                MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) relativeLayout.findViewById(R.id.ntn);
                if (mMSwitchBtn != null) {
                    mMSwitchBtn.setSwitchListener(new e0(this, mMSwitchBtn));
                } else {
                    mMSwitchBtn = null;
                }
                this.f431067p = mMSwitchBtn;
                View viewFindViewById2 = relativeLayout.findViewById(R.id.eti);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new f0(this));
                }
                View viewFindViewById3 = relativeLayout.findViewById(R.id.iic);
                if (viewFindViewById3 != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById3.getLayoutParams();
                    if (layoutParams2 != null && (layoutParams2 instanceof LinearLayout.LayoutParams)) {
                        layoutParams2.height += com.tencent.mm.ui.nk.c(B3());
                        viewFindViewById3.setLayoutParams(layoutParams2);
                    }
                    viewFindViewById3.setOnClickListener(g0.f430692d);
                }
            } else {
                relativeLayout = null;
            }
            this.f431066o = relativeLayout;
            this.f431064m = true;
        }
        this.f431069r = i16;
        RelativeLayout relativeLayout2 = this.f431066o;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
            relativeLayout2.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
        }
        MMSwitchBtn mMSwitchBtn2 = this.f431067p;
        if (mMSwitchBtn2 == null) {
            return;
        }
        zd2.v0 v0Var = (zd2.v0) business(zd2.v0.class);
        if (v0Var != null && (j0VarK4 = v0Var.K4()) != null) {
            bool = (Boolean) j0VarK4.getValue();
        }
        mMSwitchBtn2.setCheck(bool != null ? bool.booleanValue() : false);
    }

    @Override // d72.e
    public boolean onBackPress() {
        RelativeLayout relativeLayout = this.f431066o;
        if (!(relativeLayout != null && relativeLayout.getVisibility() == 0)) {
            return false;
        }
        N3();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        androidx.lifecycle.j0 j0VarK4;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        i0 i0Var = new i0(this);
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (v0Var != null && (j0VarK4 = v0Var.K4()) != null) {
            j0VarK4.observeForever(i0Var);
        }
        this.f431065n = i0Var;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        zd2.v0 v0Var;
        androidx.lifecycle.j0 j0VarK4;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        N3();
        kotlinx.coroutines.q2 q2Var = this.f431068q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        androidx.lifecycle.k0 k0Var = this.f431065n;
        if (k0Var != null && (v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class)) != null && (j0VarK4 = v0Var.K4()) != null) {
            j0VarK4.removeObserver(k0Var);
        }
        this.f431065n = null;
        this.f431066o = null;
        this.f431067p = null;
        this.f431064m = false;
    }
}
