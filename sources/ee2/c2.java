package ee2;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;

/* loaded from: classes3.dex */
public final class c2 implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f220601a;

    public c2(r2 r2Var) {
        this.f220601a = r2Var;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        r2 r2Var = this.f220601a;
        td2.b bVar = r2Var.f389178c;
        boolean z16 = false;
        if (bVar != null) {
            bVar.setMiniWinPermission(false);
        }
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_FORCE_TASK", true);
        td2.b bVar2 = r2Var.f389178c;
        if (bVar2 != null && bVar2.isSwipeBack()) {
            z16 = true;
        }
        bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", z16 ? 1 : 3);
        bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 13);
        td2.b bVar3 = r2Var.f389178c;
        if (bVar3 != null) {
            bVar3.statusChange(aj0.b.B, bundle);
        }
        r2Var.l();
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        r2 r2Var = this.f220601a;
        td2.b bVar = r2Var.f389178c;
        if (bVar != null) {
            bVar.setMiniWinPermission(false);
        }
        Bundle bundle = new Bundle();
        td2.b bVar2 = r2Var.f389178c;
        if (bVar2 != null) {
            bVar2.statusChange(aj0.b.G, bundle);
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        r2 r2Var = this.f220601a;
        td2.b bVar = r2Var.f389178c;
        if (bVar != null) {
            bVar.setMiniWinPermission(false);
        }
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        Bundle bundle = new Bundle();
        td2.b bVar2 = r2Var.f389178c;
        if (bVar2 != null) {
            bVar2.statusChange(aj0.b.E, bundle);
        }
    }
}
