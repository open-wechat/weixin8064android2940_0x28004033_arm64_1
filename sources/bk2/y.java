package bk2;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class y implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f16810a;

    public y(b0 b0Var) {
        this.f16810a = b0Var;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        b0 b0Var = this.f16810a;
        m2.j(b0Var.f16669p, "request miniWindow, onResultAllow", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        b0Var.s1();
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        b0 b0Var = this.f16810a;
        m2.e(b0Var.f16669p, "request miniWindow, onResultCancel", null);
        ((dk2.j) b0Var.P0(dk2.j.class)).M3(false);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        b0 b0Var = this.f16810a;
        m2.e(b0Var.f16669p, "request miniWindow, onResultRefuse", null);
        ((dk2.j) b0Var.P0(dk2.j.class)).M3(false);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }
}
