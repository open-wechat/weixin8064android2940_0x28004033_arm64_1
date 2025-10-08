package com.tencent.mm.ui.tools;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import kotlin.Metadata;
import wq4.lz;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/ui/tools/ShareToStatusUI;", "Lcom/tencent/mm/pluginsdk/ui/AutoLoginActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ShareToStatusUI extends AutoLoginActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f196935e;

    /* renamed from: f, reason: collision with root package name */
    public int f196936f = -1;

    /* renamed from: g, reason: collision with root package name */
    public Uri f196937g;

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean K6() throws Throwable {
        if (nt0.n8.h() && !rg0.m.s()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareToStatusUI", "not login", null);
        if (!com.tencent.mm.sdk.platformtools.a0.f181955j || !getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("gprs_alert", true)) {
            O6(false);
        }
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public void M6(com.tencent.mm.pluginsdk.ui.p loginResult, Intent intent) throws Throwable {
        kotlin.jvm.internal.o.g(loginResult, "loginResult");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (l8.f197237a[loginResult.ordinal()] != 1) {
            finish();
            return;
        }
        setIntent(intent);
        int iO = com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SystemShareControlBitset"), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "now permission = %d", Integer.valueOf(iO));
        if ((iO & 2) <= 0) {
            O6(true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToStatusUI", "now allowed to share to friend", null);
            finish();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        return true;
    }

    public final void O6(boolean z16) throws Throwable {
        if (getIntent() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToStatusUI", "deal fail, intent is null", null);
            P6(1);
            finish();
            return;
        }
        String action = getIntent().getAction();
        if (com.tencent.mm.sdk.platformtools.x8.K0(action)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToStatusUI", "deal fail, action is null", null);
            P6(1);
            finish();
            return;
        }
        String strResolveType = getIntent().resolveType(this);
        int i16 = 0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strResolveType)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToStatusUI", "getFileType, mimeType is NONE", null);
        } else {
            kotlin.jvm.internal.o.d(strResolveType);
            if (wk5.n0.y(strResolveType, "image", true)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "getFileType, mimeType is image", null);
                i16 = 1;
            } else if (wk5.n0.y(strResolveType, "video", true)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "getFileType, mimeType is video", null);
                i16 = 2;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "getFileType, mimeType is NONE", null);
            }
        }
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToStatusUI", "deal fail, mimeType is illegal\uff1a" + strResolveType, null);
            P6(3);
            finish();
            return;
        }
        Bundle bundleE = com.tencent.mm.sdk.platformtools.c2.e(getIntent());
        if (!kotlin.jvm.internal.o.b(action, "android.intent.action.SEND") || bundleE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToStatusUI", "deal fail, action or bundle is illegal, action: " + action + "  bundle:" + bundleE, null);
            P6(1);
            finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "send signal: " + action, null);
        Parcelable parcelable = bundleE.getParcelable("android.intent.extra.STREAM");
        if (parcelable == null || !(parcelable instanceof Uri)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToStatusUI", "deal fail, uri is null or illegal\uff1a" + parcelable, null);
            P6(2);
            finish();
            return;
        }
        Uri uri = (Uri) parcelable;
        if (!com.tencent.mm.sdk.platformtools.x8.W0(uri)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToStatusUI", "deal fail, not accept, " + parcelable, null);
            P6(2);
            finish();
            return;
        }
        this.f196937g = uri;
        this.f196936f = i16;
        String str = wp4.e.f394261a;
        if (!com.tencent.mm.sdk.platformtools.x8.e1(this, uri)) {
            Q6(uri, i16, z16);
            return;
        }
        boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 145, getString(R.string.hht), getString(Build.VERSION.SDK_INT < 33 ? R.string.fip : R.string.msk));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "checkPermission checkMediaStorage[%b]", Boolean.valueOf(zGa));
        if (zGa) {
            Q6(uri, i16, z16);
        }
    }

    public final void P6(int i16) {
        R6();
        co.a.makeText(this, i16 != 1 ? i16 != 2 ? i16 != 3 ? R.string.f48897j40 : R.string.f48899j42 : R.string.f48898j41 : R.string.f48900j43, 1).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x027f  */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q6(android.net.Uri r20, int r21, boolean r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 945
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShareToStatusUI.Q6(android.net.Uri, int, boolean):void");
    }

    public final void R6() {
        try {
            ProgressDialog progressDialog = this.f196935e;
            if (progressDialog != null) {
                kotlin.jvm.internal.o.d(progressDialog);
                if (progressDialog.isShowing()) {
                    ProgressDialog progressDialog2 = this.f196935e;
                    kotlin.jvm.internal.o.d(progressDialog2);
                    progressDialog2.dismiss();
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ShareToStatusUI", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        nt0.n8.e().s(837, this);
        R6();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) throws Throwable {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (grantResults.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "onRequestPermissionsResult requestCode[%d], grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(grantResults[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 145) {
            if (grantResults[0] != 0) {
                tw4.e1.B(this, getString(R.string.hhi), getString(R.string.hht), getString(R.string.g6z), getString(R.string.fic), false, new m8(this), new n8(this));
                return;
            }
            Uri uri = this.f196937g;
            if (uri == null) {
                finish();
            } else {
                kotlin.jvm.internal.o.d(uri);
                Q6(uri, this.f196936f, false);
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) throws Throwable {
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToStatusUI", "onSceneEnd, errType = " + i16 + ", errCode = " + i16 + ", errMsg = " + str, null);
        nt0.n8.e().s(837, this);
        R6();
        if (scene instanceof com.tencent.mm.modelsimple.b0) {
            if (i16 == 0 && i17 == 0) {
                O6(false);
            } else if (scene.getReqResp() != null) {
                com.tencent.mm.network.v0 reqResp = scene.getReqResp();
                kotlin.jvm.internal.o.e(reqResp, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
                com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) reqResp).f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CheckShareExtensionResponse");
                lz lzVar = (lz) fVar;
                if (com.tencent.mm.sdk.platformtools.x8.K0(lzVar.f404520d)) {
                    O6(false);
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", lzVar.f404520d);
                    intent.putExtra("showShare", false);
                    intent.putExtra("show_bottom", false);
                    intent.putExtra("needRedirect", false);
                    oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent, null);
                }
            }
            finish();
        }
    }
}
