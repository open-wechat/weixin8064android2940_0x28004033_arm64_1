package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u00a2\u0006\u0004\b\u000f\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0007H\u0016\u00a8\u0006\u0013"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiScanItem$CheckScanItemTask", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", BaseSwitches.V, "", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "in", "q", "Lcom/tencent/mm/plugin/appbrand/jsapi/scanner/s;", ProviderConstants.API_PATH, "<init>", "(Lcom/tencent/mm/plugin/appbrand/jsapi/scanner/s;)V", "inParcel", "(Landroid/os/Parcel;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class JsApiScanItem$CheckScanItemTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiScanItem$CheckScanItemTask> CREATOR = new q();

    /* renamed from: f, reason: collision with root package name */
    public int f78040f;

    /* renamed from: g, reason: collision with root package name */
    public String f78041g;

    /* renamed from: h, reason: collision with root package name */
    public final s f78042h;

    public JsApiScanItem$CheckScanItemTask(s sVar) {
        this.f78041g = "";
        this.f78042h = sVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        this.f78040f = in6.readInt();
        String string = in6.readString();
        if (string == null) {
            string = "";
        }
        this.f78041g = string;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        r();
        s sVar = this.f78042h;
        if (sVar != null) {
            int i16 = this.f78040f;
            String str = this.f78041g;
            if (i16 != 0) {
                HashMap map = new HashMap();
                map.put("errCode", Integer.valueOf(i16));
                if (!(str.length() > 0)) {
                    str = "unknown error";
                }
                c0 c0Var = sVar.f78073g;
                if (c0Var != null) {
                    c0Var.a(sVar.f78075i, sVar.r("fail: ".concat(str), map));
                    return;
                }
                return;
            }
            c0 c0Var2 = sVar.f78073g;
            String str2 = sVar.f78074h;
            int i17 = sVar.f78075i;
            Activity activityP0 = c0Var2 != null ? c0Var2.p0() : null;
            if (activityP0 == null) {
                if (c0Var2 != null) {
                    c0Var2.a(i17, sVar.o("fail:internal error invalid android context"));
                    return;
                }
                return;
            }
            ue.h.a(activityP0).f(new r(sVar, c0Var2, i17));
            ScanGoodsRequest scanGoodsRequest = new ScanGoodsRequest();
            scanGoodsRequest.f149330n = 2;
            scanGoodsRequest.f149331o = 1;
            scanGoodsRequest.f149323d = true;
            scanGoodsRequest.f149324e = false;
            scanGoodsRequest.f149325f = false;
            scanGoodsRequest.f149326g = false;
            scanGoodsRequest.f149327h = true;
            scanGoodsRequest.f149339w = str2;
            ((bo3.p) ((xm3.j) n0.c(xm3.j.class))).getClass();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        Context context = a3.f181960a;
        if (gp.b.i(context, false, null) || gp.b.x(context) || gp.b.c(context, false)) {
            m2.e("MicroMsg.JsApiScanItem", "scanItem camera is using now, can not call scanItem", null);
            this.f78040f = 1001;
            this.f78041g = "camera is using";
        } else {
            this.f78040f = 0;
            this.f78041g = "ok";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.f78040f);
        dest.writeString(this.f78041g);
    }

    public JsApiScanItem$CheckScanItemTask(Parcel inParcel) {
        kotlin.jvm.internal.o.g(inParcel, "inParcel");
        this.f78041g = "";
        q(inParcel);
    }
}
