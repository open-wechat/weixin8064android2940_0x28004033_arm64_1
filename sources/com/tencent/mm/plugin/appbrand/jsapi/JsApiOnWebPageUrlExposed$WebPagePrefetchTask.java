package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import java.util.ArrayList;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007\u00a2\u0006\u0004\b\r\u0010\u000eB7\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\t\u00a2\u0006\u0004\b\r\u0010\u0017B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0004\b\r\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016\u00a8\u0006\u001b"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/JsApiOnWebPageUrlExposed$WebPagePrefetchTask", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", BaseSwitches.V, "Landroid/os/Parcel;", "in", "q", "parcel", "", "flags", "writeToParcel", "describeContents", "<init>", "()V", "Lcom/tencent/mm/plugin/appbrand/jsapi/j0;", ProviderConstants.API_PATH, "Lcom/tencent/mm/plugin/appbrand/jsapi/l;", "component", "callbackId", "", "urlListStr", "bizType", "(Lcom/tencent/mm/plugin/appbrand/jsapi/j0;Lcom/tencent/mm/plugin/appbrand/jsapi/l;ILjava/lang/String;I)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/n8", "plugin-luggage-wechat-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class JsApiOnWebPageUrlExposed$WebPagePrefetchTask extends MainProcessTask {
    public static final n8 CREATOR = new n8(null);

    /* renamed from: f, reason: collision with root package name */
    public final j0 f74154f;

    /* renamed from: g, reason: collision with root package name */
    public final l f74155g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74156h;

    /* renamed from: i, reason: collision with root package name */
    public String f74157i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f74158m;

    /* renamed from: n, reason: collision with root package name */
    public String f74159n;

    /* renamed from: o, reason: collision with root package name */
    public int f74160o;

    public JsApiOnWebPageUrlExposed$WebPagePrefetchTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(android.os.Parcel r4) {
        /*
            r3 = this;
            super.q(r4)
            if (r4 == 0) goto La
            java.lang.String r0 = r4.readString()
            goto Lb
        La:
            r0 = 0
        Lb:
            r3.f74157i = r0
            r0 = 0
            if (r4 == 0) goto L18
            int r1 = r4.readInt()
            r2 = 1
            if (r1 != r2) goto L18
            goto L19
        L18:
            r2 = r0
        L19:
            r3.f74158m = r2
            if (r4 == 0) goto L21
            int r0 = r4.readInt()
        L21:
            r3.f74160o = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.JsApiOnWebPageUrlExposed$WebPagePrefetchTask.q(android.os.Parcel):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        r();
        boolean z16 = this.f74158m;
        String strO = null;
        j0 j0Var = this.f74154f;
        int i16 = this.f74156h;
        l lVar = this.f74155g;
        if (z16) {
            if (lVar != null) {
                if (j0Var != null) {
                    String str = this.f74159n;
                    if (str == null) {
                        str = "ok";
                    }
                    strO = j0Var.o(str);
                }
                lVar.a(i16, strO);
                return;
            }
            return;
        }
        if (lVar != null) {
            if (j0Var != null) {
                String str2 = this.f74159n;
                if (str2 == null) {
                    str2 = "fail";
                }
                strO = j0Var.o(str2);
            }
            lVar.a(i16, strO);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        this.f74158m = false;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f74157i)) {
            this.f74159n = "fail:urlList is null";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed.WebPagePrefetchTask", "fail:urlList is null", null);
        } else {
            ArrayList arrayList = new ArrayList();
            try {
                lf0.e eVar = new lf0.e(this.f74157i);
                if (eVar.length() <= 0) {
                    this.f74159n = "fail:urlList is decode array fail";
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed.WebPagePrefetchTask", "fail:urlList is decode array fail", null);
                } else {
                    int length = eVar.length();
                    int i16 = 0;
                    while (true) {
                        boolean z16 = true;
                        if (i16 >= length) {
                            break;
                        }
                        lf0.g gVarK = eVar.k(i16);
                        String strOptString = gVarK.optString("url");
                        if (strOptString == null || !wk5.n0.K(strOptString)) {
                            z16 = false;
                        }
                        if (z16) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed.WebPagePrefetchTask", "decode url is empty", null);
                        } else {
                            int iOptInt = gVarK.optInt("bizScene");
                            String strOptString2 = gVarK.optString("extInfo");
                            sj1.b0 b0Var = new sj1.b0();
                            b0Var.f356750a = strOptString;
                            b0Var.f356758i = strOptString2;
                            b0Var.f356752c = 177;
                            b0Var.f356759j = iOptInt;
                            b0Var.f356751b = gVarK.optString("prefetchId", "");
                            arrayList.add(b0Var);
                        }
                        i16++;
                    }
                    if (arrayList.isEmpty()) {
                        this.f74159n = "fail:decode list is empty";
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed.WebPagePrefetchTask", "fail:decode list is empty", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed.WebPagePrefetchTask", "doOnWebPageUrlExposed  bizType:" + this.f74160o, null);
                        if (this.f74160o == 1) {
                            ((rj1.c1) ((sj1.f0) rg0.j1.s(sj1.f0.class))).i(arrayList);
                        } else {
                            ((rj1.c1) ((sj1.f0) rg0.j1.s(sj1.f0.class))).h(arrayList);
                        }
                        this.f74159n = "ok";
                        this.f74158m = true;
                    }
                }
            } catch (Exception unused) {
                this.f74159n = "fail:parse error";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed.WebPagePrefetchTask", "fail:parse error", null);
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f74157i);
        parcel.writeInt(this.f74158m ? 1 : 0);
        parcel.writeInt(this.f74160o);
    }

    public JsApiOnWebPageUrlExposed$WebPagePrefetchTask(j0 j0Var, l lVar, int i16, String str, int i17) {
        this();
        this.f74154f = j0Var;
        this.f74155g = lVar;
        this.f74156h = i16;
        this.f74157i = str;
        this.f74160o = i17;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JsApiOnWebPageUrlExposed$WebPagePrefetchTask(Parcel parcel) {
        this();
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f74157i = parcel.readString();
        this.f74158m = parcel.readInt() == 1;
        this.f74160o = parcel.readInt();
    }
}
