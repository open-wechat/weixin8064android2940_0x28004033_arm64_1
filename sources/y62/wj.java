package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class wj extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f432073m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f432074n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f432075o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3() {
        RelativeLayout relativeLayout = this.f432073m;
        if (relativeLayout != null) {
            relativeLayout.animate().translationY(com.tencent.mm.ui.nk.b(relativeLayout.getContext()).y).setDuration(200L).start();
            relativeLayout.postDelayed(new oj(relativeLayout), 200L);
        }
    }

    public final void O3(int i16) {
        if (this.f432073m == null) {
            RelativeLayout relativeLayout = (RelativeLayout) G3(R.id.fpg, R.id.fpf);
            if (relativeLayout != null) {
                this.f432074n = (ImageView) relativeLayout.findViewById(R.id.hlm);
                ImageView imageView = (ImageView) relativeLayout.findViewById(R.id.r6d);
                if (imageView != null) {
                    ld2.u.p(this, null, null, new rj(imageView, null), 3, null);
                }
                relativeLayout.setOnClickListener(new sj(this));
                View viewFindViewById = relativeLayout.findViewById(R.id.b5i);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new tj(this, i16));
                }
                View viewFindViewById2 = relativeLayout.findViewById(R.id.mvb);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new uj(this, i16));
                }
            } else {
                relativeLayout = null;
            }
            this.f432073m = relativeLayout;
        }
        ImageView imageView2 = this.f432074n;
        if (imageView2 != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(nt0.w1.s());
            String strD = q0VarQ0 != null ? q0VarQ0.d() : null;
            if (strD == null) {
                strD = "";
            }
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.l().c(new oe2.w(strD, null, 2, null), imageView2, p1Var.h(oe2.o1.f319033o));
        }
        RelativeLayout relativeLayout2 = this.f432073m;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
            relativeLayout2.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 3);
        jSONObject.put("click_soure", i16);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.M1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void P3(int i16) {
        if (((zd2.v0) business(zd2.v0.class)).f444217s3 && ((zd2.v0) business(zd2.v0.class)).Q3() == 1) {
            boolean zI3 = I3();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveHonorVisitorGuideController", "#showCard isLandscape:" + zI3, null);
            if (zI3) {
                K3(new vj(this, i16));
            } else {
                O3(i16);
            }
        }
    }

    @Override // d72.e
    public boolean onBackPress() {
        RelativeLayout relativeLayout = this.f432073m;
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
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        x52.nl nlVar = x52.nl.f420402a;
        if (this.f432075o) {
            return;
        }
        ld2.u.p(this, null, null, new qj(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        N3();
        this.f432073m = null;
        this.f432074n = null;
    }
}
