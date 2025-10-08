package cq2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.qn;
import dl.rn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes10.dex */
public class l0 extends a {

    /* renamed from: e, reason: collision with root package name */
    public String f205331e;

    /* renamed from: f, reason: collision with root package name */
    public String f205332f;

    @Override // fq2.a
    public boolean A7(boolean z16, boolean z17, Bundle bundle) {
        return false;
    }

    @Override // fq2.a
    public void D(OpenFingerPrintAuthEvent openFingerPrintAuthEvent, int i16) {
        if (TextUtils.isEmpty(this.f205331e)) {
            m2.j("MicroMsg.FingerPrintMgrImpl", "fail gen encrypted_pay_info!", null);
        } else {
            m2.j("MicroMsg.FingerPrintMgrImpl", "success gen encrypted_pay_info!", null);
        }
        if (TextUtils.isEmpty(this.f205332f)) {
            m2.j("MicroMsg.FingerPrintMgrImpl", "fail gen encrypted_pay_sign!", null);
        } else {
            m2.j("MicroMsg.FingerPrintMgrImpl", "success gen encrypted_pay_sign!", null);
        }
        m2.j("MicroMsg.FingerPrintMgrImpl", "callback FingerPrintAuthEvent onSuccess()", null);
        if (openFingerPrintAuthEvent != null) {
            qn qnVar = openFingerPrintAuthEvent.f51943g;
            if (qnVar.f213934c != null) {
                rn rnVar = new rn();
                rnVar.f214003f = type();
                rnVar.f213998a = 0;
                rnVar.f213999b = this.f205331e;
                rnVar.f214000c = this.f205332f;
                rnVar.f214001d = i16;
                openFingerPrintAuthEvent.f51944h = rnVar;
                qnVar.f213934c.run();
            }
        }
        this.f205331e = "";
        this.f205332f = "";
    }

    @Override // cq2.a, fq2.a
    public Map D4() {
        return null;
    }

    @Override // fq2.a
    public boolean D6() {
        return n0.c();
    }

    @Override // fq2.a
    public boolean H6() {
        return this.f205266d.u8(a3.f181960a);
    }

    @Override // fq2.a
    public int L1(fq2.c cVar, int i16, int i17) {
        return 0;
    }

    @Override // fq2.a
    public void N7() {
        m2.j("MicroMsg.FingerPrintMgrImpl", "initFP", null);
        this.f205266d.prepare();
    }

    @Override // fq2.a
    public int f3(fq2.c cVar, int i16, boolean z16) {
        this.f205266d.k8(a3.f181960a, new dq2.f(d2.IML.f205293e), new k0(this, cVar));
        return 0;
    }

    @Override // fq2.a
    public boolean h1() {
        return true;
    }

    @Override // fq2.a
    public boolean i6() {
        return false;
    }

    @Override // fq2.a
    public boolean isRoot() {
        return false;
    }

    @Override // fq2.a
    public boolean l0() {
        return false;
    }

    @Override // fq2.a
    public boolean r9() {
        boolean zT4 = this.f205266d.T4();
        m2.j("MicroMsg.FingerPrintMgrImpl", "isDeviceHasFingerPrint:%s", Boolean.valueOf(zT4));
        return zT4;
    }

    @Override // fq2.a
    public Map t() {
        return null;
    }

    @Override // fq2.a
    public int type() {
        return this.f205266d.W7();
    }

    @Override // fq2.a
    public void userCancel() {
        this.f205266d.cancel();
    }

    @Override // fq2.a
    public void v6(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.android.settings.fingerprint.FingerprintSettings");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/huawei/securitymgr/HwFingerprintAuth", "startRigesterFinger", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/huawei/securitymgr/HwFingerprintAuth", "startRigesterFinger", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // fq2.a
    public boolean v9() {
        return true;
    }
}
