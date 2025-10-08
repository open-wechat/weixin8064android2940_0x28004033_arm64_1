package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Vector;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask> CREATOR = new b7();

    /* renamed from: f */
    public String f76842f;

    /* renamed from: g */
    public String f76843g;

    /* renamed from: h */
    public boolean f76844h;

    /* renamed from: i */
    public String f76845i;

    /* renamed from: m */
    public String f76846m;

    /* renamed from: n */
    public String f76847n;

    /* renamed from: o */
    public int f76848o;

    /* renamed from: s */
    public String f76852s;

    /* renamed from: t */
    public Runnable f76853t;

    /* renamed from: u */
    public Activity f76854u;

    /* renamed from: v */
    public com.tencent.mm.plugin.appbrand.jsapi.l f76855v;

    /* renamed from: x */
    public f21.g f76857x;

    /* renamed from: y */
    public f21.h f76858y;

    /* renamed from: p */
    public int f76849p = 0;

    /* renamed from: q */
    public int f76850q = 0;

    /* renamed from: r */
    public int f76851r = 0;

    /* renamed from: w */
    public ProgressDialog f76856w = null;

    public JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f76842f = parcel.readString();
        this.f76843g = parcel.readString();
        this.f76845i = parcel.readString();
        this.f76846m = parcel.readString();
        this.f76847n = parcel.readString();
        this.f76848o = parcel.readInt();
        this.f76844h = parcel.readInt() == 1;
        this.f76849p = parcel.readInt();
        this.f76851r = parcel.readInt();
        this.f76850q = parcel.readInt();
        this.f76852s = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        int i16 = this.f76851r;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "CLIENT_EVENT_INIT", null);
            return;
        }
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "CLIENT_EVENT_FINISH", null);
            ProgressDialog progressDialog = this.f76856w;
            if (progressDialog != null) {
                progressDialog.dismiss();
                this.f76856w = null;
            }
            Runnable runnable = this.f76853t;
            if (runnable != null) {
                ((q6) runnable).run();
                return;
            }
            return;
        }
        if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "CLIENT_EVENT_SHOW_DIALOG", null);
            Activity activity = this.f76854u;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(activity, activity.getString(R.string.yv), this.f76854u.getString(R.string.a2l), true, true, new x6(this));
            this.f76856w = r3VarP;
            r3VarP.setOnKeyListener(new a7(this));
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "CLIENT_EVENT_PROGRESS", null);
            HashMap map = new HashMap();
            map.put("tempFilePath", this.f76843g);
            map.put("percent", Integer.valueOf(this.f76849p));
            String string = new JSONObject(map).toString();
            u6 u6Var = new u6(null);
            u6Var.u(this.f76855v);
            u6Var.f76779f = string;
            u6Var.m();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        f21.b bVar;
        Vector vector;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "runInMainProcess mainEvent:%d, clientEvent:%d", Integer.valueOf(this.f76850q), Integer.valueOf(this.f76851r));
        boolean zFa = false;
        if (this.f76850q == 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "user cancel upload the file, remove callback", null);
            f21.d dVarMa = h9.ma();
            f21.g gVar = this.f76857x;
            Vector vector2 = dVarMa.f225709b;
            if (vector2 != null && gVar != null) {
                vector2.remove(gVar);
            }
            f21.d dVarMa2 = h9.ma();
            f21.h hVar = this.f76858y;
            Vector vector3 = dVarMa2.f225708a;
            if (vector3 != null && hVar != null) {
                vector3.remove(hVar);
            }
            h9.ma().b(this.f76843g);
            this.f76850q = 0;
            this.f76851r = 1;
            c();
            return;
        }
        AppBrandLocalMediaObject appBrandLocalMediaObjectD = AppBrandLocalMediaObjectManager.d(this.f76842f, this.f76843g);
        if (appBrandLocalMediaObjectD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "getItemByLocalId return mediaObject is null, ", null);
            this.f76851r = 1;
            c();
            return;
        }
        f21.b bVar2 = new f21.b();
        bVar2.f225701a = appBrandLocalMediaObjectD.f71700d;
        bVar2.f225702b = appBrandLocalMediaObjectD.f71701e;
        String str = this.f76843g;
        boolean z16 = x8.f182599a;
        bVar2.f225704d = hu0.x1.b("appbrandmediafile", System.currentTimeMillis(), str, str);
        h9.Ia().a(bVar2);
        this.f76857x = new v6(this);
        this.f76858y = new w6(this, appBrandLocalMediaObjectD);
        f21.d dVarMa3 = h9.ma();
        f21.g gVar2 = this.f76857x;
        Vector vector4 = dVarMa3.f225709b;
        if (vector4 != null && gVar2 != null && !vector4.contains(gVar2)) {
            vector4.add(gVar2);
        }
        f21.d dVarMa4 = h9.ma();
        String str2 = appBrandLocalMediaObjectD.f71700d;
        f21.h hVar2 = this.f76858y;
        dVarMa4.getClass();
        f21.e eVarIa = h9.Ia();
        eVarIa.getClass();
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppbrandMediaCdnItemManager", "get by local id error, local id is null or nil", null);
            bVar = null;
        } else {
            bVar = (f21.b) eVarIa.f225711a.get(str2);
        }
        if (bVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppbrandCdnService", "addUploadTask get webview file chooser item  by local id failed : %s", str2);
        } else {
            if (hVar2 != null && (vector = dVarMa4.f225708a) != null && !vector.contains(hVar2)) {
                vector.add(hVar2);
            }
            bVar.f225706f = true;
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_AppbrandCdnService_1";
            lVar.f214949f = dVarMa4.f225710c;
            lVar.f214948e = true;
            lVar.field_mediaId = bVar.f225704d;
            lVar.field_fullpath = bVar.f225702b;
            lVar.field_fileType = CdnLogic.kMediaTypeBeatificFile;
            lVar.field_talker = "weixin";
            lVar.field_priority = 2;
            lVar.field_needStorage = true;
            lVar.field_isStreamMedia = false;
            lVar.field_appType = 0;
            lVar.field_bzScene = 0;
            lVar.field_force_aeskeycdn = true;
            lVar.field_trysafecdn = false;
            zFa = ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppbrandCdnService", "summersafecdn add upload cdn task : %b, force_aeskeycdn: %b, trysafecdn: %b, localid : %s ", Boolean.valueOf(zFa), Boolean.valueOf(lVar.field_force_aeskeycdn), Boolean.valueOf(lVar.field_trysafecdn), str2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "addUploadTask: add cdn upload task result : %b", Boolean.valueOf(zFa));
        if (zFa) {
            if (this.f76844h) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "show the process dialog", null);
                this.f76851r = 2;
                c();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "addUploadTask fail", null);
        this.f76851r = 1;
        f21.d dVarMa5 = h9.ma();
        f21.g gVar3 = this.f76857x;
        Vector vector5 = dVarMa5.f225709b;
        if (vector5 != null && gVar3 != null) {
            vector5.remove(gVar3);
        }
        f21.d dVarMa6 = h9.ma();
        f21.h hVar3 = this.f76858y;
        Vector vector6 = dVarMa6.f225708a;
        if (vector6 != null && hVar3 != null) {
            vector6.remove(hVar3);
        }
        h9.ma().b(appBrandLocalMediaObjectD.f71700d);
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76842f);
        parcel.writeString(this.f76843g);
        parcel.writeString(this.f76845i);
        parcel.writeString(this.f76846m);
        parcel.writeString(this.f76847n);
        parcel.writeInt(this.f76848o);
        parcel.writeInt(this.f76844h ? 1 : 0);
        parcel.writeInt(this.f76849p);
        parcel.writeInt(this.f76851r);
        parcel.writeInt(this.f76850q);
        parcel.writeString(this.f76852s);
    }

    public JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask(Parcel parcel) {
        q(parcel);
    }
}
