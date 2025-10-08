package com.tencent.luggage.sdk.jsapi.component.service;

import android.util.Log;
import com.tencent.mm.autogen.events.AppBrandNetWorkReqHeaderReceivedEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import org.chromium.net.mm.CronetJsBinding;
import org.chromium.net.mm.FileOpResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r0 extends CronetJsBinding {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f29029a;

    public r0(s0 s0Var) {
        this.f29029a = s0Var;
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public boolean checkMatchIP(String str) {
        return ia1.j0.t(str) == 2;
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public FileOpResult getAbsolutePathFromJSTempFile(String str) {
        r6 absoluteFile;
        try {
            absoluteFile = this.f29029a.f29033c.Z().getAbsoluteFile(str);
        } catch (NullPointerException e16) {
            m2.s("MicroMsg.CronetBinding", "getAbsolutePathFromJSTempFile fail: " + Log.getStackTraceString(e16), null);
            absoluteFile = null;
        }
        return absoluteFile == null ? new FileOpResult(600005, "file doesn't exist", "") : new FileOpResult(0, "ok", absoluteFile.o());
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public String[] getDownloadDomains() {
        return (String[]) this.f29029a.f29032b.f268707t.toArray(new String[0]);
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public int getDownloadMaxFileSize() {
        return this.f29029a.f29032b.f268713z;
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public String getReferer() {
        return this.f29029a.f29032b.D;
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public String[] getRequestDomains() {
        return (String[]) this.f29029a.f29032b.f268704q.toArray(new String[0]);
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public String getTempFileDir() {
        return w6.i("wcf://networkfiles/", true);
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public String[] getUploadDomains() {
        return (String[]) this.f29029a.f29032b.f268706s.toArray(new String[0]);
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public FileOpResult moveFileToJSFile(String str, String str2) {
        f51.d dVar;
        try {
            dVar = com.tencent.mm.plugin.appbrand.jsapi.file.w1.D(this.f29029a.f29033c.g0(), new r6(z7.a(str)), str2, null);
        } catch (NullPointerException e16) {
            m2.s("MicroMsg.CronetBinding", "moveFileToJSFile fail: " + Log.getStackTraceString(e16), null);
            dVar = new f51.d(-1, "save file failed " + e16.getMessage());
        }
        return !"ok".equals(dVar.f225938b) ? new FileOpResult(603300, dVar.f225938b, "") : new FileOpResult(0, "ok", "");
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public FileOpResult moveFileToJSTempDir(String str, String str2) {
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarCreateTempFileFrom;
        zc1.e0 e0Var = new zc1.e0();
        try {
            i1VarCreateTempFileFrom = this.f29029a.f29033c.Z().createTempFileFrom(new r6(z7.a(str)), str2, true, e0Var);
        } catch (NullPointerException e16) {
            m2.s("MicroMsg.CronetBinding", "moveFileToJSTempDir fail: " + Log.getStackTraceString(e16), null);
            i1VarCreateTempFileFrom = null;
        }
        return i1VarCreateTempFileFrom == com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_EXCEED_DIRECTORY_MAX_SIZE ? new FileOpResult(603301, "fail:exceed max file size", "") : i1VarCreateTempFileFrom != com.tencent.mm.plugin.appbrand.appstorage.i1.OK ? new FileOpResult(603300, "fail:download save file error", "") : new FileOpResult(0, "ok", (String) e0Var.f443487a);
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public void onHeaderReceived(String str, String str2, int i16) {
        try {
            AppBrandNetWorkReqHeaderReceivedEvent appBrandNetWorkReqHeaderReceivedEvent = new AppBrandNetWorkReqHeaderReceivedEvent();
            dl.u uVar = appBrandNetWorkReqHeaderReceivedEvent.f51327g;
            uVar.f214190a = str;
            uVar.f214192c = new JSONObject(str2);
            uVar.f214191b = String.valueOf(i16);
            appBrandNetWorkReqHeaderReceivedEvent.e();
        } catch (JSONException e16) {
            m2.j("MicroMsg.CronetBinding", "onHeaderReceived: " + e16.getMessage(), null);
        }
    }

    @Override // org.chromium.net.mm.CronetJsBinding
    public boolean shouldCheckDomains() {
        return this.f29029a.f29032b.f268695e;
    }
}
