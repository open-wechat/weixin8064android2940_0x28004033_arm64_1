package com.tencent.mm.plugin.normsg;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.iqoo.secure.antifraud.thirdpart.CheckRiskResult;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.plugin.normsg.api.CameraStatus;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.util.HotpotService;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class NormsgDataService extends HotpotService {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f143571f = 0;

    @Override // com.tencent.mm.util.HotpotService
    public void b(int i16, Bundle bundle, Bundle bundle2) {
        byte[] bArrK;
        byte[] bArrH;
        byte[] bArrC;
        byte[] bArrJ;
        byte[] bArrG;
        String string;
        if (bundle != null) {
            bundle.setClassLoader(getApplicationContext().getClassLoader());
        }
        boolean zE4 = false;
        if (i16 == 1) {
            String string2 = bundle.getString("package_name");
            try {
                PackageManager packageManager = getApplicationContext().getPackageManager();
                string = packageManager.getApplicationInfo(string2, 0).loadLabel(packageManager).toString();
            } catch (Throwable unused) {
                string = "";
            }
            bundle2.putString("result", string);
            return;
        }
        xc3.r rVar = xc3.r.INSTANCE;
        int iOg = 2;
        if (i16 == 2) {
            try {
                zE4 = rVar.E4();
            } catch (Throwable unused2) {
            }
            bundle2.putBoolean("result", zE4);
            return;
        }
        if (i16 == 3) {
            try {
                iOg = rVar.Og();
            } catch (Throwable unused3) {
            }
            bundle2.putInt("result", iOg);
            return;
        }
        if (i16 == 4) {
            try {
                bArrG = com.tencent.mm.normsg.j.g((Intent) bundle.getParcelable("a_k_i"));
            } catch (Throwable th6) {
                m2.s("MicroMsg.NormsgDS", "run m4 error: " + th6, null);
                bArrG = new byte[0];
            }
            bundle2.putByteArray("result", bArrG);
            return;
        }
        if (i16 == 5) {
            try {
                bArrJ = com.tencent.mm.normsg.j.j(bundle.getInt("a_k_d_i"), bundle.getString("a_k_d_n"), bundle.getLong("a_k_t"), bundle.getInt("a_k_d_e_t"), bundle.getString("a_k_d_o_p"));
            } catch (Throwable th7) {
                m2.s("MicroMsg.NormsgDS", "run m5 error: " + th7, null);
                bArrJ = new byte[0];
            }
            bundle2.putByteArray("result", bArrJ);
            return;
        }
        if (i16 == 6) {
            try {
                bArrC = com.tencent.mm.normsg.j.c(bundle.getLong("a_k_r_t"), ((CameraStatus) bundle.getParcelable("a_k_c_s")).c(), ((AudioModeStatus) bundle.getParcelable("a_k_a_m_s")).b(), bundle.getLong("a_k_pr_r_t"), ((CameraStatus) bundle.getParcelable("a_k_pr_c_s")).c(), ((AudioModeStatus) bundle.getParcelable("a_k_pr_a_m_s")).b());
            } catch (Throwable th8) {
                m2.s("MicroMsg.NormsgDS", "run m6 error: " + th8, null);
                bArrC = new byte[0];
            }
            bundle2.putByteArray("result", bArrC);
            return;
        }
        if (i16 == 7) {
            try {
                bArrH = com.tencent.mm.normsg.j.h(bundle.getByteArray("a_k_a_r_i_f_o"));
            } catch (Throwable th9) {
                m2.s("MicroMsg.NormsgDS", "run m7 error: " + th9, null);
                bArrH = new byte[0];
            }
            bundle2.putByteArray("result", bArrH);
            return;
        }
        if (i16 != 8) {
            m2.s("MicroMsg.NormsgDS", "unknown op: %s", Integer.valueOf(i16));
            return;
        }
        int i17 = bundle.getInt("a_k_r_c");
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("a_k_c_r_r");
        int i18 = bundle.getInt("a_k_v_a_f_c");
        try {
            ArrayList arrayList = new ArrayList();
            if (parcelableArrayList != null) {
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    CheckRiskResult checkRiskResult = (CheckRiskResult) it.next();
                    arrayList.add(new com.tencent.mm.normsg.i(checkRiskResult.f27429d, checkRiskResult.f27430e, checkRiskResult.f27431f));
                }
            }
            bArrK = com.tencent.mm.normsg.j.k(i17, arrayList, i18);
        } catch (Throwable th10) {
            m2.s("MicroMsg.NormsgDS", "run m8 error: " + th10, null);
            bArrK = new byte[0];
        }
        bundle2.putByteArray("result", bArrK);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        com.tencent.mm.normsg.o.a(xc3.r.INSTANCE.D8());
    }
}
