package com.tencent.mm.ui.tools;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMWizardActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.lz;

@tw4.a(3)
/* loaded from: classes9.dex */
public class AddFavoriteUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f196753q = 0;

    /* renamed from: g, reason: collision with root package name */
    public DoFavoriteEvent f196756g;

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f196754e = null;

    /* renamed from: f, reason: collision with root package name */
    public Intent f196755f = null;

    /* renamed from: h, reason: collision with root package name */
    public String f196757h = null;

    /* renamed from: i, reason: collision with root package name */
    public Uri f196758i = null;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f196759m = null;

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f196760n = new a0(this);

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f196761o = new b0(this);

    /* renamed from: p, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f196762p = new c0(this);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027d A[Catch: Exception -> 0x0279, TryCatch #15 {Exception -> 0x0279, blocks: (B:118:0x0275, B:122:0x027d, B:124:0x0282), top: B:181:0x0275 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0282 A[Catch: Exception -> 0x0279, TRY_LEAVE, TryCatch #15 {Exception -> 0x0279, blocks: (B:118:0x0275, B:122:0x027d, B:124:0x0282), top: B:181:0x0275 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02b4 A[Catch: Exception -> 0x02b0, TryCatch #0 {Exception -> 0x02b0, blocks: (B:133:0x02ac, B:137:0x02b4, B:139:0x02b9), top: B:173:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02b9 A[Catch: Exception -> 0x02b0, TRY_LEAVE, TryCatch #0 {Exception -> 0x02b0, blocks: (B:133:0x02ac, B:137:0x02b4, B:139:0x02b9), top: B:173:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02eb A[Catch: Exception -> 0x02e7, TryCatch #17 {Exception -> 0x02e7, blocks: (B:148:0x02e3, B:152:0x02eb, B:154:0x02f0), top: B:183:0x02e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f0 A[Catch: Exception -> 0x02e7, TRY_LEAVE, TryCatch #17 {Exception -> 0x02e7, blocks: (B:148:0x02e3, B:152:0x02eb, B:154:0x02f0), top: B:183:0x02e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x030d A[Catch: Exception -> 0x0309, TryCatch #5 {Exception -> 0x0309, blocks: (B:160:0x0305, B:164:0x030d, B:166:0x0312), top: B:175:0x0305 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0312 A[Catch: Exception -> 0x0309, TRY_LEAVE, TryCatch #5 {Exception -> 0x0309, blocks: (B:160:0x0305, B:164:0x030d, B:166:0x0312), top: B:175:0x0305 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0305 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0275 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r8v17, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r8v18, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String K6(com.tencent.mm.ui.tools.AddFavoriteUI r19, android.net.Uri r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 817
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.AddFavoriteUI.K6(com.tencent.mm.ui.tools.AddFavoriteUI, android.net.Uri):java.lang.String");
    }

    public final void L6() {
        M6(0);
        co.a.makeText(this, R.string.j4b, 1).show();
    }

    public final void M6(int i16) {
        if (i16 != 1) {
            co.a.makeText(this, R.string.j4b, 1).show();
        } else {
            co.a.makeText(this, R.string.j49, 1).show();
        }
    }

    public final void N6(int i16, String str, String str2, boolean z16) {
        com.tencent.mm.modelsimple.b0 b0Var;
        WXMediaMessage.IMediaObject iMediaObject;
        String str3;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "dealWithFile fail, filePath is empty", null);
            return;
        }
        long jL = com.tencent.mm.vfs.w6.l(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "filelength: [%d]", Long.valueOf(jL));
        if (jL == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "dealWithFile fail, fileLength is 0", null);
            co.a.makeText(this, R.string.caw, 1).show();
            finish();
            return;
        }
        long jHb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).hb(i16);
        int iLb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).lb(i16);
        if (jL > jHb) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "dealWithFile fail, fileLength is too large", null);
            co.a.makeText(this, getString(R.string.cds, Integer.valueOf(iLb)), 1).show();
            finish();
            return;
        }
        if (!nt0.n8.h() || rg0.m.s()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AddFavoriteUI", "not logged in, jump to simple login", null);
            finish();
            R6();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        String str4 = com.tencent.mm.vfs.w6.r(str) + "." + com.tencent.mm.vfs.w6.o(str);
        if (i16 == 2) {
            WXImageObject wXImageObject = new WXImageObject();
            wXImageObject.setImagePath(str);
            b0Var = new com.tencent.mm.modelsimple.b0(1, arrayList, getCallerPackage());
            com.tencent.mm.pluginsdk.model.x1.g(doFavoriteEvent, 13, str);
            iMediaObject = wXImageObject;
        } else if (i16 != 4) {
            WXMediaMessage.IMediaObject wXFileObject = new WXFileObject(str);
            b0Var = new com.tencent.mm.modelsimple.b0(4, arrayList, getCallerPackage());
            com.tencent.mm.pluginsdk.model.x1.i(doFavoriteEvent, 13, str, str4, "", z16);
            iMediaObject = wXFileObject;
        } else {
            WXMediaMessage.IMediaObject wXVideoFileObject = new WXVideoFileObject(str);
            com.tencent.mm.modelsimple.b0 b0Var2 = new com.tencent.mm.modelsimple.b0(3, arrayList, getCallerPackage());
            com.tencent.mm.pluginsdk.model.x1.h(doFavoriteEvent, 13, str, null, 0, str4, "", z16);
            iMediaObject = wXVideoFileObject;
            b0Var = b0Var2;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage(iMediaObject);
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str5 = z7VarA.f199965f;
        if (str5 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str5, false, false);
            if (!str5.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        wXMediaMessage.title = strSubstring;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            wXMediaMessage.description = com.tencent.mm.sdk.platformtools.x8.e0(jL);
        } else {
            wXMediaMessage.description = str2;
        }
        if (jL < 30720) {
            wXMediaMessage.thumbData = com.tencent.mm.vfs.w6.O(str, 0, -1);
            str3 = null;
        } else {
            str3 = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "thumb data is exceed 30k, ignore", null);
        }
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = str3;
        req.message = wXMediaMessage;
        Bundle bundle = new Bundle();
        req.toBundle(bundle);
        bundle.putInt(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
        bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
        bundle.putString("SendAppMessageWrapper_AppId", "wx4310bbd51be7d979");
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212565i = this;
        d4Var.f212571o = new u(this);
        d4Var.f212572p = new v(this);
        this.f196756g = doFavoriteEvent;
        rg0.j1.d().a(837, this);
        rg0.j1.d().g(b0Var);
        Q6();
    }

    public final void O6() {
        ProgressDialog progressDialog = this.f196754e;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f196754e.dismiss();
    }

    public final int P6(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "map : mimeType is null", null);
            return -1;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.contains("image") || lowerCase.equals("application/vnd.google.panorama360+jpg")) {
            return 2;
        }
        return lowerCase.contains("video") ? 4 : 8;
    }

    public final void Q6() {
        this.f196754e = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new w(this));
    }

    public final void R6() {
        Intent intent = new Intent(this, (Class<?>) AddFavoriteUI.class);
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", com.tencent.mm.sdk.platformtools.x8.K0(this.f196757h) ? null : com.tencent.mm.sdk.platformtools.i1.b(getContext(), new com.tencent.mm.vfs.r6(this.f196757h)));
        intent.addFlags(268435456).addFlags(32768);
        intent.setType(getIntent().getType());
        MMWizardActivity.P6(this, new Intent(this, (Class<?>) SimpleLoginUI.class).addFlags(32768).addFlags(268435456), intent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        ArrayList arrayList;
        String strI;
        boolean zCanRead;
        Intent intent = getIntent();
        this.f196755f = intent;
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "launch : fail, intent is null", null);
            L6();
            finish();
            return;
        }
        String action = intent.getAction();
        Bundle bundleE = com.tencent.mm.sdk.platformtools.c2.e(this.f196755f);
        if (com.tencent.mm.sdk.platformtools.x8.K0(action)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "launch : fail, action is null", null);
            L6();
            finish();
            return;
        }
        if (bundleE != null) {
            Parcelable parcelable = bundleE.getParcelable("android.intent.extra.STREAM");
            if (parcelable instanceof Uri) {
                Uri uri = (Uri) parcelable;
                this.f196758i = uri;
                if (!com.tencent.mm.sdk.platformtools.x8.W0(uri)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "launch : fail, not accept, %s", this.f196758i);
                    L6();
                    finish();
                    return;
                }
            } else if (parcelable != null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "launch : fail, uri check fail, %s", parcelable);
                L6();
                finish();
                return;
            }
        }
        if (action.equals("android.intent.action.SEND")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "send signal: ".concat(action), null);
            if (this.f196758i == null) {
                Q6();
                ot4.d.b(new x(this), "AddFavoriteUI_dealWithTextHandler");
                return;
            } else {
                Q6();
                ot4.d.b(new g0(this, this.f196758i, new y(this)), "AddFavoriteUI_getFilePath");
                return;
            }
        }
        if (!action.equals("android.intent.action.SEND_MULTIPLE") || bundleE == null || !bundleE.containsKey("android.intent.extra.STREAM")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "launch : fail, uri is null", null);
            L6();
            finish();
            return;
        }
        String strResolveType = getIntent().resolveType(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "send multi: %s, mimeType %s", action, strResolveType);
        if (strResolveType == null) {
            strResolveType = "";
        }
        if (!strResolveType.contains("image")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "launch : fail, mimeType not contains image", null);
            M6(1);
            finish();
            return;
        }
        ArrayList parcelableArrayList = bundleE.getParcelableArrayList("android.intent.extra.STREAM");
        if (parcelableArrayList != null && parcelableArrayList.size() > 0) {
            arrayList = new ArrayList();
            Iterator it = parcelableArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    if (arrayList.size() <= 0) {
                        break;
                    }
                } else {
                    Parcelable parcelable2 = (Parcelable) it.next();
                    boolean z16 = false;
                    if (parcelable2 == null || !(parcelable2 instanceof Uri)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "getMultiSendFilePath failed, error parcelable, %s", parcelable2);
                    } else {
                        Uri uri2 = (Uri) parcelable2;
                        if (!com.tencent.mm.sdk.platformtools.x8.W0(uri2) || uri2.getScheme() == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "unaccepted uri: " + uri2, null);
                        } else {
                            if (eo.h.c(30) || ((qt4.b.d() || qt4.a.f340144a.a()) && eo.h.c(29))) {
                                strI = com.tencent.mm.sdk.platformtools.x8.I(this, uri2);
                                if (strI != null) {
                                    com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strI);
                                    String str = z7VarA.f199965f;
                                    if (str != null) {
                                        String strK = com.tencent.mm.vfs.e8.k(str, false, false);
                                        if (!str.equals(strK)) {
                                            z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                                        }
                                    }
                                    com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                                    if (z2VarO.a()) {
                                        com.tencent.mm.vfs.q2 q2Var = z2VarO.f199952a;
                                        String str2 = z2VarO.f199953b;
                                        String strZ = q2Var.z(str2, false);
                                        zCanRead = strZ != null ? new File(strZ).canRead() : q2Var.B(str2);
                                    } else {
                                        zCanRead = false;
                                    }
                                    if (!zCanRead) {
                                        strI = uri2.toString();
                                    }
                                }
                            } else {
                                strI = com.tencent.mm.sdk.platformtools.x8.I(this, uri2);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "multiSend uri: %s, original filePath: %s version:%s", uri2.toString(), strI, Integer.valueOf(Build.VERSION.SDK_INT));
                            String strF = wp4.e.f(strI);
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(strF)) {
                                if (com.tencent.mm.sdk.platformtools.x8.H0(strF) && com.tencent.mm.sdk.platformtools.y1.f(strF)) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "multisend file path: " + strF, null);
                                    arrayList.add(strF);
                                    z16 = true;
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AddFavoriteUI", "multisend tries to send illegal img: " + strF, null);
                                }
                            }
                        }
                    }
                    if (!z16) {
                        break;
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "getParcelableArrayList failed", null);
        }
        arrayList = null;
        this.f196759m = arrayList;
        if (arrayList != null && arrayList.size() != 0) {
            Q6();
            ot4.d.b(new z(this), "AddFavoriteUI_dealWithMultiItemHandler");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "launch : fail, filePathList is null", null);
            M6(1);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "on create", null);
        super.onCreate(bundle);
        setTitleVisibility(8);
        int iG = com.tencent.mm.sdk.platformtools.c2.g(getIntent(), "wizard_activity_result_code", 0);
        if (iG == -1 || iG == 0) {
            NotifyReceiver.d();
            initView();
        } else {
            if (iG == 1) {
                finish();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "onCreate, should not reach here, resultCode = " + iG, null);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "on Destroy", null);
        nt0.n8.e().s(837, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "on NewIntent", null);
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "on RestoreInstanceState", null);
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "on SaveInstanceState", null);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "onSceneEnd, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        O6();
        if (n1Var instanceof com.tencent.mm.modelsimple.b0) {
            if (i16 == 0 && i17 == 0) {
                DoFavoriteEvent doFavoriteEvent = this.f196756g;
                if (doFavoriteEvent != null) {
                    doFavoriteEvent.e();
                    this.f196756g = null;
                    return;
                }
                return;
            }
            if (n1Var.getReqResp() != null) {
                lz lzVar = (lz) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                if (lzVar == null || com.tencent.mm.sdk.platformtools.x8.K0(lzVar.f404520d)) {
                    DoFavoriteEvent doFavoriteEvent2 = this.f196756g;
                    if (doFavoriteEvent2 != null) {
                        doFavoriteEvent2.e();
                        this.f196756g = null;
                        return;
                    }
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("rawUrl", lzVar.f404520d);
                intent.putExtra("showShare", false);
                intent.putExtra("show_bottom", false);
                intent.putExtra("needRedirect", false);
                oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent, null);
                finish();
            }
        }
    }
}
