package iv2;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class g implements pp4.a {
    public g(h hVar) {
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.s("LiteAppJsApiBookDownloadGame", "float window permission granted", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.s("LiteAppJsApiBookDownloadGame", "onResultCancel ok:%b", Boolean.valueOf(((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a)));
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.s("LiteAppJsApiBookDownloadGame", "float window permission refused", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }
}
