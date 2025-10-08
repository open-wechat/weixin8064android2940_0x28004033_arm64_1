package com.tencent.mm.ui.tools;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(3)
/* loaded from: classes9.dex */
public class ShareScreenImgUI extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f196926i = 0;

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f196927e = null;

    /* renamed from: f, reason: collision with root package name */
    public Intent f196928f = null;

    /* renamed from: g, reason: collision with root package name */
    public String f196929g = null;

    /* renamed from: h, reason: collision with root package name */
    public Uri f196930h = null;

    public ShareScreenImgUI() {
        new i8(this);
    }

    public final void K6() {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareScreenImgUI", "filepath:[%s]", this.f196929g);
        Intent intent = getIntent();
        String strResolveType = intent.resolveType(this);
        if (strResolveType == null || strResolveType.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareScreenImgUI", "map : mimeType is null", null);
            i16 = -1;
        } else {
            String lowerCase = strResolveType.toLowerCase();
            i16 = (lowerCase.contains("image") || (Build.VERSION.SDK_INT >= 28 && lowerCase.contains("heic"))) ? 0 : 3;
        }
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareScreenImgUI", "launch, msgType is invalid", null);
            finish();
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.c2.c(getIntent(), "Intro_Switch", false) && nt0.n8.h() && !rg0.m.s()) {
            intent.setData(this.f196930h);
            intent.setClass(this, MsgRetransmitUI.class);
            intent.putExtra("Retr_File_Name", this.f196929g);
            intent.putExtra("Retr_Msg_Type", i16);
            intent.putExtra("Retr_Scene", 1);
            String str = this.f196929g;
            if (str != null && Build.VERSION.SDK_INT >= 28 && str.endsWith(".heic")) {
                intent.putExtra("Retr_Compress_Type", 1);
            }
            intent.putExtra("Retr_start_where_you_are", false);
            intent.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/tools/ShareScreenImgUI", "deal", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/ui/tools/ShareScreenImgUI", "deal", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f196929g)) {
            L6();
        } else {
            Intent intent2 = new Intent(this, (Class<?>) ShareImgUI.class);
            intent2.putExtra("android.intent.extra.STREAM", com.tencent.mm.sdk.platformtools.i1.b(getContext(), new com.tencent.mm.vfs.r6(this.f196929g)));
            intent2.addFlags(67108864);
            intent2.setType("image/*");
            intent2.setAction("android.intent.action.SEND");
            MMWizardActivity.P6(this, new Intent(this, (Class<?>) SimpleLoginUI.class).addFlags(32768).addFlags(268435456), intent2);
        }
        finish();
    }

    public final void L6() {
        co.a.makeText(this, R.string.j4b, 1).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6(java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShareScreenImgUI.M6(java.lang.String):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        Intent intent = getIntent();
        this.f196928f = intent;
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareScreenImgUI", "launch : fail, intent is null", null);
            L6();
            finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareScreenImgUI", "intent = " + this.f196928f, null);
        String action = this.f196928f.getAction();
        this.f196930h = this.f196928f.getData();
        if (com.tencent.mm.sdk.platformtools.x8.K0(action)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareScreenImgUI", "launch : fail, action is null", null);
            L6();
            finish();
            return;
        }
        Uri uri = this.f196930h;
        String str = wp4.e.f394261a;
        if (!com.tencent.mm.sdk.platformtools.x8.e1(this, uri)) {
            M6(action);
            return;
        }
        boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 145, getString(R.string.hht), Build.VERSION.SDK_INT < 33 ? getString(R.string.fip) : getString(R.string.msk));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareScreenImgUI", "checkPermission checkMediaStorage[%b]", Boolean.valueOf(zGa));
        if (zGa) {
            M6(action);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setMMTitle("");
        int iG = com.tencent.mm.sdk.platformtools.c2.g(getIntent(), "wizard_activity_result_code", 0);
        if (iG == -1 || iG == 0) {
            NotifyReceiver.d();
            initView();
        } else {
            if (iG == 1) {
                finish();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareScreenImgUI", "onCreate, should not reach here, resultCode = " + iG, null);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws Throwable {
        if (iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareScreenImgUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareScreenImgUI", "onRequestPermissionsResult requestCode[%d], grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 145) {
            return;
        }
        if (iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hhi), getString(R.string.hht), getString(R.string.g6z), getString(R.string.fic), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.tools.ShareScreenImgUI$$a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i17) {
                    int i18 = ShareScreenImgUI.f196926i;
                    ShareScreenImgUI shareScreenImgUI = this.f196931d;
                    shareScreenImgUI.getClass();
                    h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                    AppCompatActivity context = shareScreenImgUI.getContext();
                    ((g70.f) jVar).getClass();
                    pp4.u.g(context);
                    shareScreenImgUI.finish();
                }
            }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.tools.ShareScreenImgUI$$b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i17) {
                    int i18 = ShareScreenImgUI.f196926i;
                    this.f196932d.finish();
                }
            });
            return;
        }
        if (this.f196928f == null) {
            this.f196928f = getIntent();
        }
        Intent intent = this.f196928f;
        if (intent == null || intent.getAction() == null) {
            return;
        }
        M6(this.f196928f.getAction());
    }
}
