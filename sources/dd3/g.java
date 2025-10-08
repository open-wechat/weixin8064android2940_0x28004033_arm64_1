package dd3;

import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import bv4.n0;
import com.iqoo.secure.antifraud.thirdpart.CheckRiskResult;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public enum g {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final cb.c f210289d = new d(this);

    /* renamed from: e, reason: collision with root package name */
    public cb.f f210290e = null;

    /* renamed from: f, reason: collision with root package name */
    public final ServiceConnection f210291f = new f(this);

    g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    public ArrayList h() {
        ArrayList arrayList;
        Bundle bundleE;
        String size = "MicroMsg.VAFM";
        Object[] objArr = 0;
        try {
        } catch (Throwable th6) {
            m2.e(size, "check error: " + th6, objArr);
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_disable_vivo_antifraud_detect_service, 0) > 0) {
            m2.j("MicroMsg.VAFM", "disable vafm", null);
            arrayList = new ArrayList();
        } else {
            cb.f fVar = this.f210290e;
            if (fVar == null || (bundleE = ((cb.d) fVar).e()) == null) {
                arrayList = new ArrayList();
            } else {
                bundleE.setClassLoader(CheckRiskResult.class.getClassLoader());
                int i16 = bundleE.getInt("retCode");
                if (i16 != 1) {
                    m2.s("MicroMsg.VAFM", "check fail: " + i16, null);
                    arrayList = new ArrayList();
                } else {
                    arrayList = bundleE.getParcelableArrayList("riskResult") != null ? new ArrayList() : new ArrayList();
                }
            }
        }
        size = arrayList.size();
        objArr = 50;
        return size <= 50 ? arrayList : new ArrayList(arrayList.subList(0, 50));
    }

    public final void i() {
        try {
            Intent intent = new Intent();
            intent.setAction("com.vivo.intent.action.SECURE_FRAUD_DETECT");
            intent.setPackage("com.iqoo.secure");
            if (a3.f181960a.bindService(intent, this.f210291f, 1)) {
                return;
            }
            m2.e("MicroMsg.VAFM", "connect to vivo service failed", null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.VAFM", "connect to vivo service error: " + th6, null);
        }
    }
}
