package com.tencent.mm.plugin.appbrand.jsapi.bizvideochannel;

import android.os.Parcel;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import org.json.JSONObject;
import rg0.j1;
import rj1.f0;
import sj1.u;

@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\t\b\u0016\u00a2\u0006\u0004\b\r\u0010\u000eB/\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\r\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0004\b\r\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016\u00a8\u0006\u001a"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/bizvideochannel/JsApiOpenWebViewUseFastLoad$OpenWebViewUseFastLoad", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", BaseSwitches.V, "Landroid/os/Parcel;", "src", "q", "parcel", "", "flags", "writeToParcel", "describeContents", "<init>", "()V", "Lcom/tencent/mm/plugin/appbrand/jsapi/j0;", ProviderConstants.API_PATH, "Lcom/tencent/mm/plugin/appbrand/jsapi/l;", "service", "callbackId", "Lorg/json/JSONObject;", "data", "(Lcom/tencent/mm/plugin/appbrand/jsapi/j0;Lcom/tencent/mm/plugin/appbrand/jsapi/l;ILorg/json/JSONObject;)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/bizvideochannel/a", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiOpenWebViewUseFastLoad$OpenWebViewUseFastLoad extends MainProcessTask {
    public static final a CREATOR = new a(null);

    /* renamed from: f, reason: collision with root package name */
    public final j0 f75518f;

    /* renamed from: g, reason: collision with root package name */
    public final l f75519g;

    /* renamed from: h, reason: collision with root package name */
    public final int f75520h;

    /* renamed from: i, reason: collision with root package name */
    public JSONObject f75521i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f75522m;

    /* renamed from: n, reason: collision with root package name */
    public String f75523n;

    public JsApiOpenWebViewUseFastLoad$OpenWebViewUseFastLoad() {
        this.f75523n = "";
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        String string;
        super.q(parcel);
        if (parcel == null || (string = parcel.readString()) == null) {
            string = "";
        }
        this.f75521i = new JSONObject(string);
        boolean z16 = false;
        if (parcel != null && parcel.readInt() == 1) {
            z16 = true;
        }
        this.f75522m = z16;
        String string2 = parcel != null ? parcel.readString() : null;
        this.f75523n = string2 != null ? string2 : "";
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        r();
        boolean z16 = this.f75522m;
        j0 j0Var = this.f75518f;
        int i16 = this.f75520h;
        l lVar = this.f75519g;
        if (z16) {
            m2.j("MicroMsg.JsApiOpenWebViewUseFastLoad", "openWebViewUseFastLoad success", null);
            if (lVar != null) {
                lVar.a(i16, j0Var != null ? j0Var.o("ok") : null);
                return;
            }
            return;
        }
        m2.e("MicroMsg.JsApiOpenWebViewUseFastLoad", "openWebViewUseFastLoad failed %s", this.f75523n);
        if (lVar != null) {
            if (j0Var != null) {
                strO = j0Var.o("failed: " + this.f75523n);
            }
            lVar.a(i16, strO);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        ((f0) ((u) j1.s(u.class))).getClass();
        if (!p1.e(5)) {
            m2.e("MicroMsg.JsApiOpenWebViewUseFastLoad", "openWebViewUseFastLoad abtest closed", null);
            this.f75522m = false;
            this.f75523n = "abtest closed";
            c();
            return;
        }
        HashMap map = new HashMap();
        ((f0) ((u) j1.s(u.class))).s(a3.f181960a, this.f75521i, map);
        this.f75522m = o.b(map.get(oa.b.SUCCESS), Boolean.TRUE);
        Object obj = map.get("desc");
        this.f75523n = obj != null ? (String) obj : "";
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        String string;
        o.g(parcel, "parcel");
        super.writeToParcel(parcel, i16);
        JSONObject jSONObject = this.f75521i;
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "";
        }
        parcel.writeString(string);
        parcel.writeInt(this.f75522m ? 1 : 0);
        parcel.writeString(this.f75523n);
    }

    public JsApiOpenWebViewUseFastLoad$OpenWebViewUseFastLoad(j0 j0Var, l lVar, int i16, JSONObject jSONObject) {
        this.f75523n = "";
        this.f75518f = j0Var;
        this.f75519g = lVar;
        this.f75520h = i16;
        this.f75521i = jSONObject;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JsApiOpenWebViewUseFastLoad$OpenWebViewUseFastLoad(Parcel parcel) {
        this();
        o.g(parcel, "parcel");
        q(parcel);
    }
}
