package qr2;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class e implements pp4.a {

    /* renamed from: a */
    public final /* synthetic */ t f339329a;

    /* renamed from: b */
    public final /* synthetic */ boolean f339330b;

    /* renamed from: c */
    public final /* synthetic */ boolean f339331c;

    /* renamed from: d */
    public final /* synthetic */ di5.l f339332d;

    public e(t tVar, boolean z16, boolean z17, di5.l lVar) {
        this.f339329a = tVar;
        this.f339330b = z16;
        this.f339331c = z17;
        this.f339332d = lVar;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.e("MicroMsg.FlutterVoipPlugin", "minimize, onResultAllow", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        t tVar = this.f339329a;
        kotlinx.coroutines.l.d(tVar.f339362i, null, null, new d(tVar, this.f339330b, this.f339331c, this.f339332d, null), 3, null);
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.e("MicroMsg.FlutterVoipPlugin", "minimize, onResultCancel", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        this.f339332d.invoke(Boolean.FALSE);
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.e("MicroMsg.FlutterVoipPlugin", "minimize, onResultRefuse", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        this.f339332d.invoke(Boolean.FALSE);
    }
}
