package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.midas.data.APMidasPluginInfo;

/* loaded from: classes15.dex */
public class VendorManager implements IVendorCallback {
    private b vendorInfo = null;
    private IVendorCallback userCallback = null;

    public int getVendorInfo(Context context, IVendorCallback iVendorCallback) {
        this.userCallback = iVendorCallback;
        switch (l.f202216a[d.b().ordinal()]) {
            case 1:
                this.vendorInfo = new w0();
                break;
            case 2:
                this.vendorInfo = new v0();
                break;
            case 3:
                this.vendorInfo = new t();
                break;
            case 4:
                this.vendorInfo = new n0();
                break;
            case 5:
                this.vendorInfo = new w();
                break;
            case 6:
                this.vendorInfo = new p();
                break;
            case 7:
                this.vendorInfo = new s0();
                break;
            case 8:
                this.vendorInfo = new i0();
                break;
            case 9:
                this.vendorInfo = new j0();
                break;
            case 10:
                this.vendorInfo = new c0();
                break;
            case 11:
                this.vendorInfo = new m();
                break;
            case 12:
                if (d.a(context)) {
                    this.vendorInfo = new h();
                    break;
                }
                break;
        }
        if (this.vendorInfo == null && e.a()) {
            this.vendorInfo = new t();
        }
        if (this.vendorInfo == null) {
            onResult(false, "", "");
            return a.f202164a;
        }
        t0.a(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
        try {
            this.vendorInfo.a(context, this);
            if (this.vendorInfo.k()) {
                t0.a("sync");
                try {
                    onResult(this.vendorInfo.e(), this.vendorInfo.d(), this.vendorInfo.a());
                } catch (Throwable unused) {
                    onResult(false, "", "");
                }
            } else {
                try {
                    this.vendorInfo.j();
                } catch (Throwable unused2) {
                    onResult(false, "", "");
                    return a.f202165b;
                }
            }
            return 0;
        } catch (Throwable unused3) {
            onResult(false, "", "");
            return a.f202165b;
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.IVendorCallback
    public void onResult(boolean z16, String str, String str2) {
        t0.b("vm onResult ".concat(String.valueOf(z16)));
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        try {
            IVendorCallback iVendorCallback = this.userCallback;
            if (iVendorCallback != null) {
                iVendorCallback.onResult(z16, str, str2);
            }
            b bVar = this.vendorInfo;
            if (bVar != null) {
                bVar.l();
            }
        } catch (Throwable th6) {
            t0.a(th6.toString());
        }
    }
}
