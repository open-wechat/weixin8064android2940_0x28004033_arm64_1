package u75;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import com.tencent.pigeon.voipmp.TalkState;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public final class q4 implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o6 f371137a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f371138b;

    public q4(o6 o6Var, boolean z16) {
        this.f371137a = o6Var;
        this.f371138b = z16;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        StringBuilder sb6 = new StringBuilder("launchSmallWindow onResultAllow: ");
        o6 o6Var = this.f371137a;
        WeakReference weakReference = o6Var.f371092e;
        sb6.append(weakReference != null ? (Activity) weakReference.get() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", sb6.toString(), null);
        o6Var.f371107w = false;
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        WeakReference weakReference2 = o6Var.f371092e;
        if ((weakReference2 != null ? (Activity) weakReference2.get() : null) != null) {
            t2 t2Var = t2.f371180d;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t2Var.v(context, this.f371138b);
        }
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "launchSmallWindow onResultCancel: ", null);
        o6 o6Var = this.f371137a;
        o6Var.f371107w = false;
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        if (o6Var.f371106v != TalkState.CALLEND) {
            t2 t2Var = t2.f371180d;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t2.u(t2Var, context, false, false, false, 14, null);
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "launchSmallWindow onResultRefuse: ", null);
        o6 o6Var = this.f371137a;
        o6Var.f371107w = false;
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        if (o6Var.f371106v != TalkState.CALLEND) {
            t2 t2Var = t2.f371180d;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t2.u(t2Var, context, false, false, false, 14, null);
        }
    }
}
