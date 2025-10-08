package y62;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import wq4.fv0;
import wq4.m86;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class ag extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f430229m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f430230n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.assist.i9 f430231o;

    /* renamed from: p, reason: collision with root package name */
    public FinderObjectDesc f430232p;

    /* renamed from: q, reason: collision with root package name */
    public FinderMedia f430233q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430229m = "LiveGamePostController";
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N3(com.tencent.mm.protocal.protobuf.FinderObjectDesc r25, com.tencent.mm.protocal.protobuf.FinderMedia r26) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ag.N3(com.tencent.mm.protocal.protobuf.FinderObjectDesc, com.tencent.mm.protocal.protobuf.FinderMedia):void");
    }

    public final zd2.z0 O3() {
        return (zd2.z0) business(zd2.z0.class);
    }

    public final com.tencent.mm.plugin.finder.live.view.k0 P3() {
        com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
        if (kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0) {
            return (com.tencent.mm.plugin.finder.live.view.k0) kcVar;
        }
        return null;
    }

    public final ny2 Q3() {
        return (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444365i).getValue();
    }

    public final zd2.l1 R3() {
        return (zd2.l1) business(zd2.l1.class);
    }

    public final m86 S3() {
        return ((zd2.l1) business(zd2.l1.class)).f443915t;
    }

    public final void T3(fv0 fv0Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f430229m, "warn_page = " + ah0.b0.g(fv0Var), null);
        Context contextB3 = B3();
        d05.z zVar = d05.z.f207384a;
        if (!(contextB3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.live.viewmodel.b6) zVar.a((AppCompatActivity) contextB3).a(com.tencent.mm.plugin.finder.live.viewmodel.b6.class)).B3(fv0Var, new vf(fv0Var, this));
    }

    public final boolean U3() {
        zw2 zw2Var;
        ny2 ny2VarQ3 = Q3();
        return (ny2VarQ3 == null || (zw2Var = (zw2) ny2VarQ3.getCustom(1)) == null || zw2Var.getInteger(13) != 1) ? false : true;
    }

    public final void V3(boolean z16, int i16, String str) {
        Intent intent = new Intent();
        intent.putExtra("SUCC", z16);
        intent.putExtra("TITLE", B3().getResources().getString(i16));
        intent.putExtra("DESC", str);
        intent.putExtra("IS_MINI_GAME", U3());
        ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Zb(B3(), intent);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 19) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.b(1);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430231o = null;
        this.f430232p = null;
        this.f430233q = null;
    }
}
