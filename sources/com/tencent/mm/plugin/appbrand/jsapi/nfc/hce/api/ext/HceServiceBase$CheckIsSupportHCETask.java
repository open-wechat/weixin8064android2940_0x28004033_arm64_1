package com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.api.ext;

import a61.i;
import a61.j;
import a61.k;
import android.os.Parcel;
import b61.d;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u001d\b\u0017\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0010\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016\u00a8\u0006\u0015"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/nfc/hce/api/ext/HceServiceBase$CheckIsSupportHCETask", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", BaseSwitches.V, "Landroid/os/Parcel;", "dest", "", "flags", "writeToParcel", "in", "q", "La61/k;", ProviderConstants.API_PATH, "", "checkSystemSwitch", "<init>", "(La61/k;Z)V", "(Landroid/os/Parcel;)V", "CREATOR", "a61/j", "luggage-commons-jsapi-nfc-ext_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class HceServiceBase$CheckIsSupportHCETask extends MainProcessTask {
    public static final j CREATOR = new j(null);

    /* renamed from: f, reason: collision with root package name */
    public final k f77535f;

    /* renamed from: g, reason: collision with root package name */
    public int f77536g;

    /* renamed from: h, reason: collision with root package name */
    public String f77537h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f77538i;

    public HceServiceBase$CheckIsSupportHCETask(k kVar) {
        this(kVar, false, 2, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel in6) {
        o.g(in6, "in");
        super.q(in6);
        this.f77536g = in6.readInt();
        this.f77537h = in6.readString();
        this.f77538i = 1 == in6.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        r();
        k kVar = this.f77535f;
        if (kVar != null) {
            o.d(kVar);
            int i16 = this.f77536g;
            String str = this.f77537h;
            m2.j("HceApiBaseService", "checkIsSupport resultCallback errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
            if (i16 == 0) {
                i iVar = kVar.f1394a;
                if (iVar != null) {
                    iVar.onResult(i16, str);
                    return;
                }
                return;
            }
            if (x8.K0(str)) {
                str = "unknown error";
            }
            i iVar2 = kVar.f1394a;
            if (iVar2 != null) {
                iVar2.onResult(i16, str);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (!d.b()) {
            this.f77536g = 13000;
            this.f77537h = "not support NFC";
        } else if (!d.a()) {
            this.f77536g = 13002;
            this.f77537h = "not support HCE";
        } else if (!this.f77538i || d.c()) {
            this.f77536g = 0;
            this.f77537h = "support HCE and system NFC switch is opened";
        } else {
            this.f77536g = 13001;
            this.f77537h = "system NFC switch not opened";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        super.writeToParcel(dest, i16);
        dest.writeInt(this.f77536g);
        dest.writeString(this.f77537h);
        dest.writeInt(this.f77538i ? 1 : 0);
    }

    public HceServiceBase$CheckIsSupportHCETask(k kVar, boolean z16) {
        this.f77535f = kVar;
        this.f77538i = z16;
    }

    public /* synthetic */ HceServiceBase$CheckIsSupportHCETask(k kVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(kVar, (i16 & 2) != 0 ? false : z16);
    }

    public HceServiceBase$CheckIsSupportHCETask(Parcel in6) {
        o.g(in6, "in");
        q(in6);
    }
}
