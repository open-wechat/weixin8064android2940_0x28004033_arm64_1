package qb2;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;

/* loaded from: classes3.dex */
public final class jc implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f334518a;

    public jc(Context context) {
        this.f334518a = context;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        Bundle bundle = new Bundle();
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        bundle.putBoolean("PARAM_FINDER_LIVE_FORCE_TASK", v0Var != null && v0Var.F1);
        bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 3);
        bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 13);
        ncVar.h0(bundle, this.f334518a);
        tb2.e eVar = nc.E;
        if (eVar != null) {
            ncVar.l0(eVar, ncVar.e() != null, aj0.b.B, bundle, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0));
        }
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        Bundle bundle = new Bundle();
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            ncVar.l0(eVar, ncVar.e() != null, aj0.b.G, bundle, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0));
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        Bundle bundle = new Bundle();
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            ncVar.l0(eVar, ncVar.e() != null, aj0.b.E, bundle, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0));
        }
    }
}
