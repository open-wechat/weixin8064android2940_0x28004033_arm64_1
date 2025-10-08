package com.tencent.kinda.framework.app;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KDeviceService;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wxpay.g;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.r1;
import fq2.a;
import i14.u;
import i14.v;
import java.util.ArrayList;
import java.util.Collections;
import qm4.f;
import rg0.j1;

/* loaded from: classes10.dex */
public class KindaDeviceServiceImpl implements KDeviceService {
    private static final String TAG = "KindaDeviceServiceImpl";
    private byte _hellAccFlag_;
    private a mgr = (a) j1.s(a.class);

    @Override // com.tencent.kinda.gen.KDeviceService
    public void invokePhoneCall(String str) {
        m2.j(TAG, "invokePhoneCall, phoneNumber: %s", str);
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("tel:" + str));
        try {
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/kinda/framework/app/KindaDeviceServiceImpl", "invokePhoneCall", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/kinda/framework/app/KindaDeviceServiceImpl", "invokePhoneCall", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (ActivityNotFoundException e16) {
            g0.INSTANCE.B(1589L, 5L, 1L);
            m2.n(TAG, e16, "invokePhoneCall: The device may not have a phone App installed! ", new Object[0]);
            Context context2 = KindaContext.get();
            if (context2 == null) {
                m2.e(TAG, "KindaDeviceServiceImpl invokePhoneCall() KindaContext.get() return null! case 9", null);
                return;
            }
            r1 r1Var = new r1(context2);
            r1Var.g(context2.getString(R.string.kjj, str));
            r1Var.m(R.string.kl_);
            r1Var.o();
        }
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public boolean isDeviceOpenBiometricVerification() {
        if (!((g) ((f) n0.c(f.class))).f178354e) {
            r4 r4VarH = r4.H("mmkv.wallet");
            boolean z16 = r4VarH.getBoolean("MMKV_KEY_HAS_FINGER", false);
            boolean z17 = r4VarH.getBoolean("MMKV_KEY_HAS_FACE_ID", false);
            m2.j(TAG, "KindaDeviceServiceImpl.isDeviceOpenBiometricVerification, use cache, isDeviceHasFingerPrint: " + z16 + ", isDeviceHasFaceID: " + z17, null);
            return z16 || z17;
        }
        a aVar = this.mgr;
        if (aVar == null) {
            m2.s(TAG, "KindaDeviceServiceImpl.isDeviceOpenBiometricVerification, mgr == null, return false.", null);
            return false;
        }
        boolean zR9 = aVar.r9();
        boolean zL0 = this.mgr.l0();
        m2.j(TAG, "KindaDeviceServiceImpl.isDeviceOpenBiometricVerification, isDeviceHasFingerPrint: " + zR9 + ", isDeviceHasFaceID: " + zL0, null);
        return zR9 || zL0;
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public boolean isDeviceSupportFaceId() {
        a aVar = this.mgr;
        if (aVar == null) {
            m2.s(TAG, "KindaDeviceServiceImpl.isDeviceSupportFaceId, mgr == null, return false.", null);
            return false;
        }
        boolean zI6 = aVar.i6();
        m2.j(TAG, "KindaDeviceServiceImpl.isDeviceSupportFaceId, return: " + zI6, null);
        return zI6;
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public boolean isDeviceSupportTouchId() {
        a aVar = this.mgr;
        if (aVar == null) {
            m2.s(TAG, "KindaDeviceServiceImpl.isDeviceSupportFP, mgr == null, return false.", null);
            return false;
        }
        boolean zH6 = aVar.H6();
        m2.j(TAG, "KindaDeviceServiceImpl.isDeviceSupportFP, return" + zH6, null);
        return zH6;
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public boolean isDeviceTouchIdHardwareSupported() {
        return this.mgr != null;
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public boolean isRoot() {
        a aVar = this.mgr;
        if (aVar == null) {
            m2.s(TAG, "KindaDeviceServiceImpl.isRoot, mgr == null, return false.", null);
            return false;
        }
        boolean zIsRoot = aVar.isRoot();
        m2.j(TAG, "KindaDeviceServiceImpl.isRoot, return: " + zIsRoot, null);
        return zIsRoot;
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public String soterCpuId() {
        v vVarA = u.a();
        StringBuilder sb6 = new StringBuilder("KindaDeviceServiceImpl.soterCpuId, return: ");
        String str = vVarA.f266270a;
        sb6.append(str);
        m2.j(TAG, sb6.toString(), null);
        return str;
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public String soterUid() {
        v vVarA = u.a();
        StringBuilder sb6 = new StringBuilder("KindaDeviceServiceImpl.isDeviceSupportFaceId, return: ");
        String str = vVarA.f266271b;
        sb6.append(str);
        m2.j(TAG, sb6.toString(), null);
        return str;
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public void updateBiometricVerificationState(int i16, boolean z16) {
        if (i16 == 0) {
            if (this.mgr.H6()) {
                ((cq2.a) this.mgr).e(z16);
                ((cq2.a) this.mgr).d(false);
            } else if (this.mgr.i6()) {
                ((cq2.a) this.mgr).d(z16);
                ((cq2.a) this.mgr).e(false);
            }
        } else if (i16 == 1 && this.mgr.H6()) {
            ((cq2.a) this.mgr).e(z16);
            ((cq2.a) this.mgr).d(false);
        } else if (i16 == 2 && this.mgr.i6()) {
            ((cq2.a) this.mgr).d(z16);
            ((cq2.a) this.mgr).e(false);
        }
        m2.j(TAG, "KindaDeviceServiceImpl.updateBiometricVerificationState, soterOpenType: " + i16 + ", biometricVerificationState: " + z16, null);
    }

    @Override // com.tencent.kinda.gen.KDeviceService
    public boolean useLastestTouchInfo() {
        return false;
    }
}
