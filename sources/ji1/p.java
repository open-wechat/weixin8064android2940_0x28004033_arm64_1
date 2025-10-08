package ji1;

import bv4.n0;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class p implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f280194a;

    public p(k0 k0Var) {
        this.f280194a = k0Var;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.s("MicroMsg.FloatBallPermissionUtil", "float window permission granted", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        q.c(this.f280194a, j0.Allow);
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        boolean zYa = ((g70.f) ((h70.j) n0.c(h70.j.class))).ya(a3.f181960a);
        m2.s("MicroMsg.FloatBallPermissionUtil", "onResultCancel ok:%b", Boolean.valueOf(zYa));
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        q.c(this.f280194a, zYa ? j0.Allow : j0.Cancel);
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.s("MicroMsg.FloatBallPermissionUtil", "float window permission refused", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        q.c(this.f280194a, j0.Refuse);
    }
}
