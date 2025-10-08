package s85;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public final class l implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f353916a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ de4.t f353917b;

    public l(p0 p0Var, de4.t tVar) {
        this.f353916a = p0Var;
        this.f353917b = tVar;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        de4.t tVar;
        StringBuilder sb6 = new StringBuilder("launchSmallWindow onResultAllow: ");
        p0 p0Var = this.f353916a;
        WeakReference weakReference = p0Var.f353953m;
        sb6.append(weakReference != null ? (Activity) weakReference.get() : null);
        m2.j("MicroMsg.VoIPMP.CoreV2", sb6.toString(), null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        WeakReference weakReference2 = p0Var.f353953m;
        if ((weakReference2 != null ? (Activity) weakReference2.get() : null) == null || (tVar = this.f353917b) == null) {
            return;
        }
        ((s95.o) bv4.n0.c(s95.o.class)).Ag(tVar);
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.j("MicroMsg.VoIPMP.CoreV2", "launchSmallWindow onResultCancel: ", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        if (this.f353916a.f353945e != de4.n.MAIN_UI_CALL_END) {
            bv4.m mVarC = bv4.n0.c(s95.o.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s95.o.Rc((s95.o) mVarC, context, false, 2, null);
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.j("MicroMsg.VoIPMP.CoreV2", "launchSmallWindow onResultRefuse: ", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        if (this.f353916a.f353945e != de4.n.MAIN_UI_CALL_END) {
            bv4.m mVarC = bv4.n0.c(s95.o.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s95.o.Rc((s95.o) mVarC, context, false, 2, null);
        }
    }
}
