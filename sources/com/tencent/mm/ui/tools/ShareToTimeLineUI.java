package com.tencent.mm.ui.tools;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import com.tencent.mm.ui.MMWizardActivity;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import wq4.lz;

/* loaded from: classes9.dex */
public class ShareToTimeLineUI extends AutoLoginActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: h */
    public static final /* synthetic */ int f196938h = 0;

    /* renamed from: e */
    public Intent f196939e;

    /* renamed from: f */
    public ProgressDialog f196940f = null;

    /* renamed from: g */
    public Intent f196941g;

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean K6() throws Throwable {
        if (nt0.n8.h() && !rg0.m.s()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareToTimeLine", "not login", null);
        if (!com.tencent.mm.sdk.platformtools.a0.f181955j || !getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("gprs_alert", true)) {
            O6();
        }
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public void M6(com.tencent.mm.pluginsdk.ui.p pVar, Intent intent) throws Throwable {
        if (pVar.ordinal() != 0) {
            finish();
            return;
        }
        this.f196939e = intent;
        int iO = com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SystemShareControlBitset"), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToTimeLine", "now permission = %d", Integer.valueOf(iO));
        if ((iO & 2) > 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToTimeLine", "now allowed to share to friend", null);
            finish();
            return;
        }
        String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "android.intent.extra.TEXT");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToTimeLine", "postLogin, text = %s", strL);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            O6();
            return;
        }
        String str = String.format("weixin://dl/business/systemshare/?txt=%s", URLEncoder.encode(strL));
        S6();
        nt0.n8.e().a(1200, this);
        nt0.n8.e().g(new com.tencent.mm.modelsimple.i1(str, 15, null));
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        return true;
    }

    public void O6() throws Throwable {
        Intent intent = getIntent();
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToTimeLine", "launch : fail, intent is null", null);
            P6();
            finish();
            return;
        }
        String action = intent.getAction();
        Bundle bundleE = com.tencent.mm.sdk.platformtools.c2.e(intent);
        if (com.tencent.mm.sdk.platformtools.x8.K0(action)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToTimeLine", "launch : fail, action is null", null);
            P6();
            finish();
            return;
        }
        String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "Kdescription");
        String strResolveType = getIntent().resolveType(this);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strResolveType)) {
            P6();
            finish();
            return;
        }
        if (!strResolveType.contains("image")) {
            P6();
            finish();
            return;
        }
        Parcelable parcelable = bundleE.getParcelable("android.intent.extra.STREAM");
        if (parcelable instanceof Uri) {
            String str = wp4.e.f394261a;
            if (!com.tencent.mm.sdk.platformtools.x8.e1(this, (Uri) parcelable)) {
                Q6(action, bundleE, strL);
                return;
            }
        }
        boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 145, getString(R.string.hht), Build.VERSION.SDK_INT < 33 ? getString(R.string.fip) : getString(R.string.msk));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToTimeLine", "checkPermission checkMediaStorage[%b]", Boolean.valueOf(zGa));
        if (zGa) {
            Q6(action, bundleE, strL);
        }
    }

    public final void P6() {
        co.a.makeText(this, R.string.j4d, 1).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q6(java.lang.String r13, android.os.Bundle r14, java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShareToTimeLineUI.Q6(java.lang.String, android.os.Bundle, java.lang.String):void");
    }

    public final void R6(String str, String str2, int i16) {
        Intent intent = new Intent();
        ArrayList arrayList = new ArrayList();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            intent.putExtra("sns_kemdia_path", str);
            intent.putExtra("KFilterId", -1);
            arrayList.add(str);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent.putExtra("Kdescription", str2);
        }
        if (i16 == 4 && com.tencent.mm.sdk.platformtools.x8.K0(str) && !com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            arrayList.add(str2);
        }
        if (!nt0.n8.h() || rg0.m.s()) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                P6();
            } else {
                Intent intent2 = new Intent(this, (Class<?>) ShareToTimeLineUI.class);
                intent2.putExtra("android.intent.extra.STREAM", com.tencent.mm.sdk.platformtools.i1.b(getContext(), new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str))));
                intent2.addFlags(32768).addFlags(268435456);
                intent2.setType("image/*");
                intent2.setAction("android.intent.action.SEND");
                MMWizardActivity.P6(this, new Intent(this, (Class<?>) SimpleLoginUI.class).addFlags(268435456).addFlags(32768), intent2);
            }
            finish();
            return;
        }
        intent.putExtra("K_go_to_SnsTimeLineUI", true);
        intent.putExtra("Ksnsupload_source", 12);
        if (i16 == 0) {
            intent.putExtra("KBlockAdd", true);
        }
        intent.setClassName(this, "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        this.f196941g = intent;
        com.tencent.mm.modelsimple.b0 b0Var = i16 != 0 ? i16 != 4 ? null : new com.tencent.mm.modelsimple.b0(5, arrayList, getCallerPackage()) : new com.tencent.mm.modelsimple.b0(1, arrayList, getCallerPackage());
        if (b0Var != null) {
            nt0.n8.e().a(837, this);
            rg0.j1.d().g(b0Var);
            S6();
        }
    }

    public final void S6() {
        this.f196940f = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new p8(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        nt0.n8.e().s(837, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws Throwable {
        if (iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToTimeLine", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToTimeLine", "onRequestPermissionsResult requestCode[%d], grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 145) {
            return;
        }
        if (iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hhi), getString(R.string.hht), getString(R.string.g6z), getString(R.string.fic), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.tools.ShareToTimeLineUI$$a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i17) {
                    int i18 = ShareToTimeLineUI.f196938h;
                    ShareToTimeLineUI shareToTimeLineUI = this.f196942d;
                    shareToTimeLineUI.getClass();
                    h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                    AppCompatActivity context = shareToTimeLineUI.getContext();
                    ((g70.f) jVar).getClass();
                    pp4.u.g(context);
                    shareToTimeLineUI.finish();
                }
            }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.tools.ShareToTimeLineUI$$b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i17) {
                    int i18 = ShareToTimeLineUI.f196938h;
                    this.f196943d.finish();
                }
            });
            return;
        }
        if (this.f196939e == null) {
            this.f196939e = getIntent();
        }
        Intent intent = this.f196939e;
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String strL = com.tencent.mm.sdk.platformtools.c2.l(this.f196939e, "Kdescription");
        Q6(this.f196939e.getAction(), com.tencent.mm.sdk.platformtools.c2.e(this.f196939e), strL);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToTimeLine", "onSceneEnd, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        nt0.n8.e().s(1200, this);
        ProgressDialog progressDialog = this.f196940f;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f196940f.dismiss();
        }
        if (n1Var instanceof com.tencent.mm.modelsimple.i1) {
            if (i16 == 0 && i17 == 0) {
                O6();
                return;
            } else {
                P6();
                finish();
                return;
            }
        }
        if (n1Var instanceof com.tencent.mm.modelsimple.b0) {
            if (i16 == 0 && i17 == 0) {
                Intent intent = this.f196941g;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/tools/ShareToTimeLineUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/ui/tools/ShareToTimeLineUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (n1Var.getReqResp() != null) {
                lz lzVar = (lz) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                if (lzVar == null || com.tencent.mm.sdk.platformtools.x8.K0(lzVar.f404520d)) {
                    Intent intent2 = this.f196941g;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/ui/tools/ShareToTimeLineUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(this, "com/tencent/mm/ui/tools/ShareToTimeLineUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    Intent intent3 = new Intent();
                    intent3.putExtra("rawUrl", lzVar.f404520d);
                    intent3.putExtra("showShare", false);
                    intent3.putExtra("show_bottom", false);
                    intent3.putExtra("needRedirect", false);
                    oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent3, null);
                }
            }
            finish();
        }
    }
}
