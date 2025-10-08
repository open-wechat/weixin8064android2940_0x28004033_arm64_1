package k83;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;

/* loaded from: classes13.dex */
public final class c4 implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.voip.ui.e f287322a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d4 f287323b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f287324c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f287325d;

    public c4(com.tencent.mm.plugin.voip.ui.e eVar, d4 d4Var, Intent intent, boolean z16) {
        this.f287322a = eVar;
        this.f287323b = d4Var;
        this.f287324c = intent;
        this.f287325d = z16;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) throws Resources.NotFoundException {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        com.tencent.mm.plugin.voip.ui.e eVar = this.f287322a;
        eVar.d();
        if (eVar.a()) {
            this.f287323b.h(this.f287324c, this.f287325d);
        }
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        this.f287322a.b();
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        this.f287322a.b();
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }
}
