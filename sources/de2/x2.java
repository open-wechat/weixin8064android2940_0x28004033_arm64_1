package de2;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import qb2.nc;

/* loaded from: classes3.dex */
public final class x2 implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f210563a;

    public x2(k4 k4Var) {
        this.f210563a = k4Var;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        k4 k4Var = this.f210563a;
        if (((zd2.v0) k4Var.f389186a.a(zd2.v0.class)).P4()) {
            k4.k(k4Var);
            nc ncVar = nc.f334681a;
            ei0.v0 v0Var = nc.f334685c;
            th0.q qVar = v0Var instanceof th0.q ? (th0.q) v0Var : null;
            if (qVar != null) {
                qVar.Y0(null, nc.f334711w);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_FORCE_TASK", true);
        td2.a aVar = k4Var.f389172c;
        bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", aVar != null && aVar.isSwipeBack() ? 1 : 3);
        bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 13);
        td2.a aVar2 = k4Var.f389172c;
        if (aVar2 != null) {
            aVar2.statusChange(aj0.b.B, bundle);
        }
        td2.a aVar3 = k4Var.f389172c;
        if (aVar3 != null) {
            aVar3.setMiniWinPermission(false);
        }
        k4Var.K();
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        k4 k4Var = this.f210563a;
        td2.a aVar = k4Var.f389172c;
        if (aVar != null) {
            aVar.setMiniWinPermission(false);
        }
        Bundle bundle = new Bundle();
        td2.a aVar2 = k4Var.f389172c;
        if (aVar2 != null) {
            aVar2.statusChange(aj0.b.G, bundle);
        }
        k4.k(k4Var);
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        k4 k4Var = this.f210563a;
        td2.a aVar = k4Var.f389172c;
        if (aVar != null) {
            aVar.setMiniWinPermission(false);
        }
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        Bundle bundle = new Bundle();
        td2.a aVar2 = k4Var.f389172c;
        if (aVar2 != null) {
            aVar2.statusChange(aj0.b.E, bundle);
        }
        k4.k(k4Var);
    }
}
