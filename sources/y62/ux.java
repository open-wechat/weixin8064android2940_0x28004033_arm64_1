package y62;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.ku1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class ux extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public boolean f431945m;

    /* renamed from: n, reason: collision with root package name */
    public androidx.lifecycle.k0 f431946n;

    /* renamed from: o, reason: collision with root package name */
    public zd2.v0 f431947o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        androidx.lifecycle.j0 j0VarK4;
        super.onLiveStart(v61Var);
        if (((zd2.x0) business(zd2.x0.class)).S3()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSkinSegCommentMsgController", "onLiveStart:isVoiceRoomLive, return", null);
            return;
        }
        if (((zd2.x0) business(zd2.x0.class)).R3()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSkinSegCommentMsgController", "onLiveStart:isScreenCastGameMode, return", null);
            return;
        }
        if (((zd2.x0) business(zd2.x0.class)).N3()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSkinSegCommentMsgController", "onLiveStart:isKTVRoomLive, return", null);
            return;
        }
        boolean zB = false;
        if (th0.q.Q1 != null) {
            zd2.v0 v0Var = this.f431947o;
            if (v0Var != null && (j0VarK4 = v0Var.K4()) != null) {
                zB = kotlin.jvm.internal.o.b(j0VarK4.getValue(), Boolean.TRUE);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSkinSegCommentMsgController", "append msg in onLiveStart. value=" + zB, null);
            int i16 = zB ? R.string.dad : R.string.dac;
            ku1 ku1Var = new ku1();
            ku1Var.set(3, 10001);
            ku1Var.set(2, B3().getResources().getString(i16));
            qb2.u8 u8Var = qb2.u8.f334992a;
            ku1Var.set(6, qb2.u8.f334999h);
            ((zd2.t4) business(zd2.t4.class)).f444085f.add(new qb2.vc(ku1Var));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        androidx.lifecycle.j0 j0VarK4;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        tx txVar = new tx(this);
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        this.f431947o = v0Var;
        if (v0Var != null && (j0VarK4 = v0Var.K4()) != null) {
            j0VarK4.observeForever(txVar);
        }
        this.f431946n = txVar;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        androidx.lifecycle.j0 j0VarK4;
        zd2.v0 v0Var;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        androidx.lifecycle.k0 k0Var = this.f431946n;
        if (k0Var != null) {
            zd2.v0 v0Var2 = this.f431947o;
            if (v0Var2 != null && (v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class)) != null) {
                ah0.z.a(np2.b.f313277b, "liveSliceNotMatch", kotlin.jvm.internal.o.b(v0Var2, v0Var), null, null, false, false, null, 124, null);
            }
            zd2.v0 v0Var3 = this.f431947o;
            if (v0Var3 != null && (j0VarK4 = v0Var3.K4()) != null) {
                j0VarK4.removeObserver(k0Var);
            }
        }
        this.f431946n = null;
        this.f431947o = null;
    }
}
