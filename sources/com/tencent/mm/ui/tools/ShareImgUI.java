package com.tencent.mm.ui.tools;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import com.tencent.mm.ui.transmit.SelectNoSupportUI;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.io.Closeable;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.lz;

/* loaded from: classes9.dex */
public class ShareImgUI extends AutoLoginActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: x */
    public static final /* synthetic */ int f196908x = 0;

    /* renamed from: e */
    public ProgressDialog f196909e = null;

    /* renamed from: f */
    public DialogInterface.OnCancelListener f196910f = null;

    /* renamed from: g */
    public Intent f196911g = null;

    /* renamed from: h */
    public final ArrayList f196912h = new ArrayList();

    /* renamed from: i */
    public int f196913i = 0;

    /* renamed from: m */
    public String f196914m = null;

    /* renamed from: n */
    public String f196915n = null;

    /* renamed from: o */
    public Uri f196916o = null;

    /* renamed from: p */
    public ArrayList f196917p = null;

    /* renamed from: q */
    public Intent f196918q = null;

    /* renamed from: r */
    public boolean f196919r = false;

    /* renamed from: s */
    public final int f196920s = 1;

    /* renamed from: t */
    public final int f196921t = 2;

    /* renamed from: u */
    public final com.tencent.mm.sdk.platformtools.q3 f196922u = new y7(this);

    /* renamed from: v */
    public Boolean f196923v = null;

    /* renamed from: w */
    public boolean f196924w = false;

    public static void O6(ShareImgUI shareImgUI, boolean z16) {
        com.tencent.mm.modelsimple.b0 b0Var;
        WXMediaMessage.IMediaObject wXFileObject;
        String strSubstring;
        Intent intent = shareImgUI.getIntent();
        int iZ6 = shareImgUI.Z6(intent.resolveType(shareImgUI));
        if (iZ6 == 0 && com.tencent.mm.sdk.platformtools.y1.c(shareImgUI.f196914m)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "fix msg type to emoji.", null);
            iZ6 = 5;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "filepath:[%s], msgType:%d", shareImgUI.f196914m, Integer.valueOf(iZ6));
        if (iZ6 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "launch, msgType is invalid", null);
            shareImgUI.finish();
            return;
        }
        ArrayList arrayList = shareImgUI.f196917p;
        if (arrayList != null && iZ6 == 0 && arrayList.size() > 9) {
            intent.setClass(shareImgUI, SelectNoSupportUI.class);
            intent.putExtra("sharePictureTo", "friend");
            intent.addFlags(268435456).addFlags(67108864);
            shareImgUI.f196918q = intent;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(shareImgUI, arrayList2.toArray(), "com/tencent/mm/ui/tools/ShareImgUI", "deal", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            shareImgUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(shareImgUI, "com/tencent/mm/ui/tools/ShareImgUI", "deal", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            shareImgUI.finish();
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(shareImgUI.f196914m) && com.tencent.mm.sdk.platformtools.x8.H0(shareImgUI.f196914m) && !com.tencent.mm.sdk.platformtools.y1.f(shareImgUI.f196914m)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareImgUI", "try to share illegal image.", null);
            shareImgUI.S6(0);
            shareImgUI.finish();
            return;
        }
        if (!nt0.n8.h() || rg0.m.s()) {
            if (shareImgUI.b7()) {
                return;
            }
            shareImgUI.S6(0);
            shareImgUI.finish();
            return;
        }
        if (iZ6 == 5 && !com.tencent.mm.sdk.platformtools.x8.K0(shareImgUI.f196914m)) {
            long jL = com.tencent.mm.vfs.w6.l(shareImgUI.f196914m);
            if (jL > ho.c.a()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13459, Long.valueOf(jL), 1, "", 2);
                co.a.makeText(shareImgUI, R.string.bvm, 1).show();
                shareImgUI.finish();
                return;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            if ((com.tencent.mm.sdk.platformtools.x.F(shareImgUI.f196914m, options) != null && options.outHeight > ho.c.c()) || options.outWidth > ho.c.c()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13459, Long.valueOf(jL), 1, "", 2);
                co.a.makeText(shareImgUI, R.string.bvm, 1).show();
                shareImgUI.finish();
                return;
            }
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(shareImgUI.f196914m);
        ArrayList arrayList3 = shareImgUI.f196912h;
        if (zK0 || iZ6 != 3) {
            if (com.tencent.mm.sdk.platformtools.c2.c(shareImgUI.getIntent(), "Intro_Switch", false) || !nt0.n8.h() || rg0.m.s()) {
                if (shareImgUI.b7()) {
                    return;
                }
                shareImgUI.S6(0);
                shareImgUI.finish();
                return;
            }
            intent.setData(shareImgUI.f196916o);
            intent.setClass(shareImgUI, MsgRetransmitUI.class);
            intent.addFlags(268435456).addFlags(67108864);
            intent.putExtra("Retr_File_Name", shareImgUI.f196914m);
            intent.putStringArrayListExtra("Retr_File_Path_List", shareImgUI.f196917p);
            intent.putExtra("Retr_Msg_Type", iZ6);
            intent.putExtra("Retr_Scene", 1);
            intent.putExtra("Retr_start_where_you_are", false);
            intent.putExtra("KISFileFromCopyTmpPath", shareImgUI.f196919r);
            nt0.n8.e().s(837, shareImgUI);
            nt0.n8.e().a(837, shareImgUI);
            ArrayList arrayList4 = new ArrayList();
            if (com.tencent.mm.sdk.platformtools.x8.K0(shareImgUI.f196914m)) {
                arrayList4.addAll(shareImgUI.f196917p);
            } else {
                arrayList4.add(shareImgUI.f196914m);
                if (Build.VERSION.SDK_INT >= 28 && shareImgUI.f196914m.endsWith(".heic")) {
                    intent.putExtra("Retr_Compress_Type", 1);
                }
            }
            if (iZ6 == 1) {
                b0Var = new com.tencent.mm.modelsimple.b0(3, arrayList4, shareImgUI.getCallerPackage());
                com.tencent.mm.plugin.base.stub.e0.q(1);
            } else {
                b0Var = new com.tencent.mm.modelsimple.b0(1, arrayList4, shareImgUI.getCallerPackage());
            }
            rg0.j1.d().g(b0Var);
            arrayList3.add(b0Var);
            shareImgUI.a7();
            shareImgUI.f196918q = intent;
            return;
        }
        String str = shareImgUI.f196914m;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "dealWithFile fail, filePath is empty", null);
            co.a.makeText(shareImgUI, R.string.j4_, 1).show();
            shareImgUI.finish();
            return;
        }
        boolean z17 = z16 & (qy1.d.g().i("clicfg_attachment_copy_form_thirdfile_share", 1, true, true) == 1);
        if (!z17 && !com.tencent.mm.sdk.platformtools.x8.E0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "dealWithFile fail, filePath is refer to private file.", null);
            co.a.makeText(shareImgUI, R.string.j4_, 1).show();
            shareImgUI.finish();
            return;
        }
        long jL2 = com.tencent.mm.vfs.w6.l(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "filelength: [%d]", Long.valueOf(jL2));
        if (jL2 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "dealWithFile fail, fileLength is 0", null);
            co.a.makeText(shareImgUI, R.string.j4_, 1).show();
            shareImgUI.finish();
            return;
        }
        long j16 = ho.c.j();
        if (jL2 > j16) {
            ((kp4.e) ((e00.j) bv4.n0.c(e00.j.class))).aa(com.tencent.mm.vfs.w6.o(str), jL2, 0, 3, "");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "summerbig dealWithFile fail, fileLength is too large fileLength[%d],filePath[%s] ", Long.valueOf(jL2), str);
            co.a.makeText(shareImgUI, shareImgUI.getString(R.string.j4a, Long.valueOf((j16 / 1024) / 1024)), 1).show();
            if (z17) {
                com.tencent.mm.vfs.w6.h(str);
            }
            shareImgUI.finish();
            return;
        }
        com.tencent.mm.plugin.base.stub.e0.q(0);
        if (iZ6 != 0) {
            wXFileObject = new WXFileObject(str);
        } else {
            WXImageObject wXImageObject = new WXImageObject();
            wXImageObject.setImagePath(str);
            wXFileObject = wXImageObject;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXFileObject);
        if (com.tencent.mm.sdk.platformtools.x8.K0(shareImgUI.f196915n)) {
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
        } else {
            strSubstring = shareImgUI.f196915n;
        }
        wXMediaMessage.title = strSubstring;
        wXMediaMessage.description = com.tencent.mm.sdk.platformtools.x8.e0(jL2);
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = null;
        req.message = wXMediaMessage;
        Bundle bundle = new Bundle();
        req.toBundle(bundle);
        bundle.putInt(ConstantsAPI.SDK_VERSION, com.tencent.mm.opensdk.constants.Build.SDK_INT);
        bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
        bundle.putString("SendAppMessageWrapper_AppId", "wx4310bbd51be7d979");
        shareImgUI.c7(shareImgUI, SelectConversationUI.class).putExtra("Select_Conv_NextStep", shareImgUI.c7(shareImgUI, SendAppMessageWrapperUI.class).putExtras(bundle).putExtra("animation_pop_in", true));
        if (!nt0.n8.h() || rg0.m.s()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareImgUI", "not logged in, jump to simple login", null);
            MMWizardActivity.P6(shareImgUI, new Intent(shareImgUI, (Class<?>) SimpleLoginUI.class), shareImgUI.getIntent().addFlags(67108864));
            return;
        }
        rg0.j1.d().s(837, shareImgUI);
        rg0.j1.d().a(837, shareImgUI);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(str);
        com.tencent.mm.modelsimple.b0 b0Var2 = new com.tencent.mm.modelsimple.b0(4, arrayList5, shareImgUI.getCallerPackage());
        rg0.j1.d().g(b0Var2);
        arrayList3.add(b0Var2);
        shareImgUI.a7();
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
    }

    public static void P6(ShareImgUI shareImgUI, g8 g8Var, ArrayList arrayList) {
        shareImgUI.getClass();
        if (g8Var != null) {
            shareImgUI.runOnUiThread(new b8(shareImgUI, g8Var, arrayList));
        }
    }

    public static String Q6(ShareImgUI shareImgUI, Uri uri) throws Throwable {
        Intent intent;
        shareImgUI.getClass();
        if (uri == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "uri is null!", null);
            return null;
        }
        String scheme = uri.getScheme();
        if (com.tencent.mm.sdk.platformtools.x8.K0(scheme)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "input uri error. %s", uri);
            return null;
        }
        if (scheme.equalsIgnoreCase("file")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "getFilePath : scheme is SCHEME_FILE", null);
            String path = uri.getPath();
            String strF = wp4.e.f(path);
            if (strF != null) {
                return strF;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "[-] getFilePath : fail, safePath is null.", null);
            throw new IllegalAccessException("safePath is null while process path: " + path);
        }
        if (scheme.equalsIgnoreCase("content")) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "getFilePath : scheme is SCHEME_CONTENT: " + uri.toString(), null);
                Cursor cursorQuery = shareImgUI.getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "getFilePath : fail, cursor is null", null);
                    return null;
                }
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    String lowerCase = uri.toString().toLowerCase();
                    if (!lowerCase.startsWith("content://com.android.contacts/contacts/as_vcard") && !lowerCase.startsWith("content://com.android.contacts/contacts/as_multi_vcard") && !lowerCase.startsWith("content://com.mediatek.calendarimporter") && (((intent = shareImgUI.f196911g) == null || !intent.getType().equals("text/x-vcalendar")) && vn.v1.f384945m.f384866l != 1)) {
                        cursorQuery.close();
                        String strI = com.tencent.mm.sdk.platformtools.x8.I(shareImgUI, uri);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "Util.getFilePath ret:%s", strI);
                        return strI;
                    }
                    return shareImgUI.X6(uri, cursorQuery);
                }
                cursorQuery.close();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "getFilePath : fail, cursor getCount is 0 or moveToFirst fail", null);
                return null;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ShareImgUI", e16, "SCHEME_CONTENT", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "unknown scheme", null);
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean K6() {
        if (nt0.n8.h() && !rg0.m.s()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareImgUI", "not login", null);
        this.f196911g = getIntent();
        if (!com.tencent.mm.sdk.platformtools.a0.f181955j || !getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("gprs_alert", true)) {
            Y6();
        }
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public void M6(com.tencent.mm.pluginsdk.ui.p pVar, Intent intent) {
        if (pVar.ordinal() != 0) {
            finish();
            tw4.f.i(this);
            return;
        }
        this.f196911g = intent;
        int iO = com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SystemShareControlBitset"), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "now permission = %d", Integer.valueOf(iO));
        if ((iO & 1) > 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "now allowed to share to friend", null);
            finish();
            return;
        }
        String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "android.intent.extra.TEXT");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "postLogin, text = %s", strL);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            Y6();
            return;
        }
        String str = String.format("weixin://dl/business/systemshare/?txt=%s", URLEncoder.encode(strL));
        a7();
        nt0.n8.e().s(1200, this);
        nt0.n8.e().a(1200, this);
        com.tencent.mm.modelsimple.i1 i1Var = new com.tencent.mm.modelsimple.i1(str, 15, null);
        nt0.n8.e().g(i1Var);
        this.f196912h.add(i1Var);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        return true;
    }

    public final void R6(Intent intent) {
        if (intent == null || !this.f196924w) {
            return;
        }
        intent.putExtra("Result_Recevier", new ShareFileResultReceiver(com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper()), this.f196914m));
    }

    public final void S6(int i16) {
        if (i16 == 1) {
            co.a.makeText(this, R.string.j49, 1).show();
        } else if (i16 != 2) {
            co.a.makeText(this, R.string.j4b, 1).show();
        } else {
            co.a.makeText(this, R.string.j48, 1).show();
        }
    }

    public final void T6(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "dealWithTextByOldWay", null);
        String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "android.intent.extra.TEXT");
        String strL2 = com.tencent.mm.sdk.platformtools.c2.l(intent, "android.intent.extra.SUBJECT");
        WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXTextObject(strL));
        wXMediaMessage.description = strL;
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = null;
        req.message = wXMediaMessage;
        Bundle bundle = new Bundle();
        req.toBundle(bundle);
        bundle.putInt(ConstantsAPI.SDK_VERSION, com.tencent.mm.opensdk.constants.Build.SDK_INT);
        bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
        bundle.putString("SendAppMessageWrapper_AppId", "wx4310bbd51be7d979");
        Intent intentC7 = c7(this, SelectConversationUI.class);
        intentC7.putExtra("Select_Conv_NextStep", c7(this, SendAppMessageWrapperUI.class).putExtras(bundle).putExtra("animation_pop_in", true));
        if (!nt0.n8.h() || rg0.m.s()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareImgUI", "not logged in, jump to simple login", null);
            MMWizardActivity.P6(this, new Intent(this, (Class<?>) SimpleLoginUI.class), getIntent().addFlags(67108864));
            return;
        }
        nt0.n8.e().s(837, this);
        nt0.n8.e().a(837, this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(strL2 + "|" + strL);
        com.tencent.mm.modelsimple.b0 b0Var = new com.tencent.mm.modelsimple.b0(5, arrayList, getCallerPackage());
        rg0.j1.d().g(b0Var);
        this.f196912h.add(b0Var);
        a7();
        this.f196918q = intentC7;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U6(java.lang.String r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShareImgUI.U6(java.lang.String, android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.io.Closeable, java.io.InputStream] */
    public final String V6(String str, Uri uri, boolean z16) throws Throwable {
        ?? r06;
        Closeable closeable;
        OutputStream outputStreamL;
        String str2 = "getShareFilePath deleteFile:";
        if (this.f196923v == null) {
            boolean z17 = true;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_open_share_img_use_fileprovider_copy_path, 1) != 1) {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (!vs4.c.a()) {
                    z17 = false;
                }
            }
            this.f196923v = Boolean.valueOf(z17);
        }
        OutputStream outputStream = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "getShareFilePath useCopyFilePath == " + this.f196923v, null);
        if (!this.f196923v.booleanValue()) {
            com.tencent.mm.plugin.base.stub.e0.q(10);
            return str;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && z16) {
            com.tencent.mm.plugin.base.stub.e0.q(17);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "getShareFilePath srcPath is exists and canRead, return srcPath:" + str, null);
            return str;
        }
        com.tencent.mm.plugin.base.stub.e0.q(11);
        try {
            try {
                uri = getContentResolver().openInputStream(uri);
                try {
                    if (uri != 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strW6 = W6(str);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strW6)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "getShareFilePath tmpPath == null , use srcPath:" + str, null);
                            com.tencent.mm.plugin.base.stub.e0.q(12);
                            com.tencent.mm.sdk.platformtools.x8.v1(uri);
                            return str;
                        }
                        if (com.tencent.mm.vfs.w6.k(strW6)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "getShareFilePath deleteFile:" + strW6, null);
                            com.tencent.mm.vfs.w6.h(strW6);
                        }
                        outputStreamL = com.tencent.mm.vfs.w6.L(strW6, false);
                        try {
                            byte[] bArr = new byte[4096];
                            long j16 = 0;
                            while (true) {
                                int i16 = uri.read(bArr);
                                if (i16 == -1) {
                                    break;
                                }
                                outputStreamL.write(bArr);
                                j16 += i16;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "getShareFilePath copy cost(ms):" + (System.currentTimeMillis() - jCurrentTimeMillis) + "  size(KB):" + (j16 / 1024.0f), null);
                            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(strW6));
                            if (r6Var.m() && r6Var.h()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "getShareFilePath tmpFile can use:" + strW6, null);
                                com.tencent.mm.plugin.base.stub.e0.q(13);
                                str = strW6;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareImgUI", "getShareFilePath tmpFile can not use, use srcPath:" + str, null);
                                com.tencent.mm.plugin.base.stub.e0.q(14);
                            }
                            outputStream = outputStreamL;
                        } catch (Exception e16) {
                            e = e16;
                            closeable = uri;
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ShareImgUI", e, "", new Object[0]);
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "getShareFilePath copy exception, use srcPath:" + str, null);
                            com.tencent.mm.plugin.base.stub.e0.q(16);
                            com.tencent.mm.sdk.platformtools.x8.v1(closeable);
                            com.tencent.mm.sdk.platformtools.x8.v1(outputStreamL);
                            return str;
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareImgUI", "getShareFilePath inputStream == null, copy fail, use srcPath:" + str, null);
                        com.tencent.mm.plugin.base.stub.e0.q(15);
                    }
                    com.tencent.mm.sdk.platformtools.x8.v1(uri);
                    com.tencent.mm.sdk.platformtools.x8.v1(outputStream);
                } catch (Exception e17) {
                    e = e17;
                    outputStreamL = null;
                    closeable = uri;
                } catch (Throwable th6) {
                    th = th6;
                    str2 = null;
                    outputStream = uri;
                    r06 = str2;
                    com.tencent.mm.sdk.platformtools.x8.v1(outputStream);
                    com.tencent.mm.sdk.platformtools.x8.v1(r06);
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                closeable = null;
                outputStreamL = null;
            } catch (Throwable th7) {
                th = th7;
                r06 = 0;
                com.tencent.mm.sdk.platformtools.x8.v1(outputStream);
                com.tencent.mm.sdk.platformtools.x8.v1(r06);
                throw th;
            }
            return str;
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public final String W6(String str) {
        return qd3.p.Ba() + com.tencent.mm.sdk.platformtools.z2.a(System.currentTimeMillis() + "_" + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0189 A[Catch: Exception -> 0x01fe, TRY_ENTER, TryCatch #10 {Exception -> 0x01fe, blocks: (B:205:0x0189, B:207:0x018e, B:209:0x0193, B:216:0x01b7, B:218:0x01bc, B:226:0x01e1, B:228:0x01e6), top: B:245:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x018e A[Catch: Exception -> 0x01fe, TryCatch #10 {Exception -> 0x01fe, blocks: (B:205:0x0189, B:207:0x018e, B:209:0x0193, B:216:0x01b7, B:218:0x01bc, B:226:0x01e1, B:228:0x01e6), top: B:245:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0193 A[Catch: Exception -> 0x01fe, PHI: r7
  0x0193: PHI (r7v15 java.io.FileOutputStream) = (r7v13 java.io.FileOutputStream), (r7v14 java.io.FileOutputStream), (r7v16 java.io.FileOutputStream) binds: [B:208:0x0191, B:219:0x01bf, B:229:0x01e9] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #10 {Exception -> 0x01fe, blocks: (B:205:0x0189, B:207:0x018e, B:209:0x0193, B:216:0x01b7, B:218:0x01bc, B:226:0x01e1, B:228:0x01e6), top: B:245:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01b7 A[Catch: Exception -> 0x01fe, TRY_ENTER, TryCatch #10 {Exception -> 0x01fe, blocks: (B:205:0x0189, B:207:0x018e, B:209:0x0193, B:216:0x01b7, B:218:0x01bc, B:226:0x01e1, B:228:0x01e6), top: B:245:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01bc A[Catch: Exception -> 0x01fe, TRY_LEAVE, TryCatch #10 {Exception -> 0x01fe, blocks: (B:205:0x0189, B:207:0x018e, B:209:0x0193, B:216:0x01b7, B:218:0x01bc, B:226:0x01e1, B:228:0x01e6), top: B:245:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01e1 A[Catch: Exception -> 0x01fe, TRY_ENTER, TryCatch #10 {Exception -> 0x01fe, blocks: (B:205:0x0189, B:207:0x018e, B:209:0x0193, B:216:0x01b7, B:218:0x01bc, B:226:0x01e1, B:228:0x01e6), top: B:245:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x01e6 A[Catch: Exception -> 0x01fe, TRY_LEAVE, TryCatch #10 {Exception -> 0x01fe, blocks: (B:205:0x0189, B:207:0x018e, B:209:0x0193, B:216:0x01b7, B:218:0x01bc, B:226:0x01e1, B:228:0x01e6), top: B:245:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01f5 A[Catch: Exception -> 0x01fd, TryCatch #11 {Exception -> 0x01fd, blocks: (B:234:0x01f0, B:236:0x01f5, B:238:0x01fa), top: B:247:0x01f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01fa A[Catch: Exception -> 0x01fd, TRY_LEAVE, TryCatch #11 {Exception -> 0x01fd, blocks: (B:234:0x01f0, B:236:0x01f5, B:238:0x01fa), top: B:247:0x01f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v27, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String X6(android.net.Uri r18, android.database.Cursor r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShareImgUI.X6(android.net.Uri, android.database.Cursor):java.lang.String");
    }

    public final void Y6() {
        Parcelable parcelable;
        Intent intent = this.f196911g;
        boolean z16 = false;
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "launch : fail, intent is null", null);
            S6(0);
            finish();
            return;
        }
        String action = intent.getAction();
        Bundle extras = this.f196911g.getExtras();
        if (com.tencent.mm.sdk.platformtools.x8.K0(action)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "launch : fail, action is null", null);
            S6(0);
            finish();
            return;
        }
        if (extras != null && (parcelable = extras.getParcelable("android.intent.extra.STREAM")) != null && (parcelable instanceof Uri)) {
            Uri uri = (Uri) parcelable;
            this.f196916o = uri;
            if (!com.tencent.mm.sdk.platformtools.x8.W0(uri)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "launch : fail, not accepted: %s", this.f196916o);
                S6(0);
                finish();
                return;
            }
        }
        Uri uri2 = this.f196916o;
        String str = wp4.e.f394261a;
        if (com.tencent.mm.sdk.platformtools.x8.e1(this, uri2)) {
            Uri uri3 = this.f196916o;
            String strL = com.tencent.mm.sdk.platformtools.c2.l(this.f196911g, "android.intent.extra.TEXT");
            if ("android.intent.action.SEND".equals(action) && uri3 == null && !com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
                z16 = true;
            }
            if (!z16) {
                boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 145, getString(R.string.hht), Build.VERSION.SDK_INT < 33 ? getString(R.string.fip) : getString(R.string.msk));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "checkPermission checkMediaStorage[%b]", Boolean.valueOf(zGa));
                if (zGa) {
                    U6(action, extras);
                    return;
                }
                return;
            }
        }
        U6(action, extras);
    }

    public final int Z6(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "map : mimeType is null", null);
            return -1;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.equalsIgnoreCase("image/gif")) {
            return 5;
        }
        if (lowerCase.contains("image")) {
            return 0;
        }
        return lowerCase.contains("video") ? 1 : 3;
    }

    public final void a7() {
        ProgressDialog progressDialog = this.f196909e;
        if (progressDialog == null || !progressDialog.isShowing()) {
            if (this.f196910f == null) {
                this.f196910f = new e8(this);
            }
            this.f196909e = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, this.f196910f);
        }
    }

    public final boolean b7() {
        Intent intent = new Intent(this, (Class<?>) ShareImgUI.class);
        if ("android.intent.action.SEND".equals(getIntent().getAction())) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f196914m)) {
                return false;
            }
            intent.putExtra("android.intent.extra.STREAM", com.tencent.mm.sdk.platformtools.i1.b(this, new com.tencent.mm.vfs.r6(this.f196914m)));
            intent.setAction("android.intent.action.SEND");
            intent.setType(getIntent().getType());
        } else {
            if (!"android.intent.action.SEND_MULTIPLE".equals(getIntent().getAction()) || com.tencent.mm.sdk.platformtools.x8.L0(this.f196917p)) {
                return false;
            }
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f196917p.size());
            Iterator it = this.f196917p.iterator();
            while (it.hasNext()) {
                arrayList.add(com.tencent.mm.sdk.platformtools.i1.b(this, new com.tencent.mm.vfs.r6((String) it.next())));
            }
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            intent.setAction("android.intent.action.SEND_MULTIPLE");
            intent.setType(getIntent().getType());
        }
        intent.addFlags(67108864);
        MMWizardActivity.P6(this, new Intent(this, (Class<?>) SimpleLoginUI.class).addFlags(32768).addFlags(268435456), intent);
        return true;
    }

    public final Intent c7(Context context, Class cls) {
        Intent intent = new Intent(context, (Class<?>) cls);
        d7(intent);
        return intent;
    }

    public final Intent d7(Intent intent) {
        Bundle extras;
        try {
            Intent intent2 = this.f196911g;
            if (intent2 != null) {
                Uri data = this.f196916o;
                if (data == null && (extras = intent2.getExtras()) != null) {
                    Object obj = extras.get("android.intent.extra.STREAM");
                    if (obj instanceof Uri) {
                        data = (Uri) obj;
                    }
                }
                if (data == null) {
                    data = this.f196911g.getData();
                }
                if (data != null) {
                    intent.setDataAndType(data, getContentResolver().getType(data));
                }
                if ((this.f196911g.getFlags() & 1) == 1) {
                    intent.addFlags(1);
                }
                if ((this.f196911g.getFlags() & 2) == 2) {
                    intent.addFlags(2);
                }
                if ((this.f196911g.getFlags() & 64) == 64) {
                    intent.addFlags(64);
                }
                if ((this.f196911g.getFlags() & 128) == 128) {
                    intent.addFlags(128);
                }
            }
        } catch (Throwable th6) {
            zn.a.a(1, "errTransitiveIntent", th6, null, th6.getMessage());
        }
        return intent;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "ShareImgUI onCreate %d", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        nt0.n8.e().s(1200, this);
        nt0.n8.e().s(837, this);
        ProgressDialog progressDialog = this.f196909e;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f196909e.dismiss();
        }
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "ShareImgUI onDestroy %d", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "ShareImgUI onPause %d", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "onRequestPermissionsResult requestCode[%d], grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 145) {
            return;
        }
        if (iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hhi), getString(R.string.hht), getString(R.string.g6z), getString(R.string.fic), false, new w7(this), new x7(this));
            return;
        }
        if (this.f196911g == null) {
            this.f196911g = getIntent();
        }
        Intent intent = this.f196911g;
        if (intent == null || intent.getAction() == null) {
            return;
        }
        U6(this.f196911g.getAction(), this.f196911g.getExtras());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "ShareImgUI onResume %d", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = str;
        objArr[3] = Integer.valueOf(n1Var != null ? n1Var.getType() : -1);
        objArr[4] = Integer.valueOf(hashCode());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "onSceneEnd, errType = %d, errCode = %d, errMsg = %s, type: %d, hashCode: %d", objArr);
        if (n1Var != null) {
            this.f196912h.remove(n1Var);
        }
        ProgressDialog progressDialog = this.f196909e;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f196909e.dismiss();
        }
        if (n1Var instanceof com.tencent.mm.modelsimple.i1) {
            if (i16 == 0 && i17 == 0) {
                Y6();
            } else {
                finish();
            }
        }
        if (n1Var instanceof com.tencent.mm.modelsimple.b0) {
            if (i16 == 0 && i17 == 0) {
                ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                Intent intent = this.f196918q;
                if (intent == null) {
                    tx4.a aVar = new tx4.a();
                    aVar.o(this.f196914m);
                    String str2 = this.f196915n;
                    String strO = com.tencent.mm.vfs.w6.o(str2);
                    long jL = com.tencent.mm.vfs.w6.l(this.f196914m);
                    bn4.b bVar = new bn4.b();
                    if (str2 == null) {
                        str2 = "";
                    }
                    int i18 = bVar.f437858d;
                    bVar.set(i18 + 2, str2);
                    bn4.a aVar2 = new bn4.a();
                    if (strO == null) {
                        strO = "";
                    }
                    aVar2.M(strO);
                    aVar2.set(aVar2.f437857d + 0, Long.valueOf(jL));
                    bVar.set(bVar.f17155e + 8, aVar2);
                    bVar.set(i18 + 6, 6);
                    qn4.c cVar = new qn4.c();
                    cVar.r(bVar);
                    aVar.m(cVar);
                    kp4.g.f293499a.b(this.f196915n, 103);
                    aVar.set(aVar.f25376d + 5, Boolean.TRUE);
                    ds2.r rVar = new ds2.r();
                    rVar.f215816a = true;
                    rVar.f215819d.f215830a = 4;
                    rVar.f215824i = new ShareImgUI$$a(this);
                    ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(this, aVar, rVar);
                } else {
                    R6(intent);
                    try {
                        Intent intent2 = this.f196918q;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent2);
                        Collections.reverse(arrayList);
                        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/tools/ShareImgUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList.get(0));
                        ie0.a.f(this, "com/tencent/mm/ui/tools/ShareImgUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    } catch (Exception e16) {
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
                    }
                }
            } else if (n1Var.getReqResp() != null) {
                lz lzVar = (lz) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                if (lzVar == null || com.tencent.mm.sdk.platformtools.x8.K0(lzVar.f404520d)) {
                    R6(this.f196918q);
                    try {
                        Intent intent3 = this.f196918q;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent3);
                        Collections.reverse(arrayList2);
                        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/ui/tools/ShareImgUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(this, "com/tencent/mm/ui/tools/ShareImgUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    } catch (Exception e17) {
                        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", com.tencent.mm.sdk.platformtools.c4.c(e17), null);
                    }
                } else {
                    Intent intent4 = new Intent();
                    intent4.putExtra("rawUrl", lzVar.f404520d);
                    intent4.putExtra("showShare", false);
                    intent4.putExtra("show_bottom", false);
                    intent4.putExtra("needRedirect", false);
                    oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent4, null);
                }
            }
            finish();
        }
    }
}
