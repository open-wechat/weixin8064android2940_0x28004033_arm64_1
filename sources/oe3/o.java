package oe3;

import android.content.IntentFilter;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import iw1.d0;
import iw1.e0;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: b */
    public static long f319190b = 1200000;

    /* renamed from: c */
    public static final o f319191c = new o();

    /* renamed from: d */
    public static final q3 f319192d = new q3(Looper.getMainLooper());

    /* renamed from: e */
    public static final n f319193e = new n(null);

    /* renamed from: f */
    public static final Runnable f319194f = new l(null);

    /* renamed from: a */
    public boolean f319195a = false;

    public static boolean b(float f16) throws JSONException {
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_process_hard_info, "", true);
        if (TextUtils.isEmpty(strFa)) {
            m2.j("MicroMsg.ProcessElf", "[checkHardOpen] json is Empty! just pass!", null);
        } else {
            try {
                JSONArray jSONArray = new JSONObject(strFa).getJSONArray("hard-open");
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    String string = jSONObject.getString("device-brand");
                    String string2 = jSONObject.getString("device-model");
                    int i17 = jSONObject.getInt("sdk-version");
                    String str = Build.BRAND + " " + w0.m();
                    int i18 = Build.VERSION.SDK_INT;
                    m2.j("MicroMsg.ProcessElf", "[checkHardOpen] name:%s model:%s version:%s | %s %s ", string, string2, Integer.valueOf(i17), str, Integer.valueOf(i18));
                    if (i17 <= i18 && str.contains(string) && str.contains(string2)) {
                        return true;
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.ProcessElf", e16, "", new Object[0]);
            }
        }
        int iNextInt = new Random().nextInt(10000);
        boolean z16 = 10000.0f * f16 > ((float) iNextInt);
        m2.j("MicroMsg.ProcessElf", "[checkHardOpen] rand:%s test:%s isEnable:%s", Float.valueOf(f16), Integer.valueOf(iNextInt), Boolean.valueOf(z16));
        return z16;
    }

    public void a() {
        try {
            this.f319195a = b(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_process_enable, 0) / 10000.0f);
            f319190b = ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_android_process_check_time, 1200000L);
        } catch (Exception e16) {
            m2.n("MicroMsg.ProcessElf", e16, "", new Object[0]);
            f319190b = 1200000L;
            this.f319195a = false;
        }
        m2.j("MicroMsg.ProcessElf", "[call] isEnable:%b CHECK_TIME:%s", Boolean.valueOf(this.f319195a), Long.valueOf(f319190b));
        if (this.f319195a) {
            q3 q3Var = f319192d;
            Runnable runnable = f319194f;
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, f319190b);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ACTION_ELF_CHECK_RESPONSE");
        intentFilter.addAction("com.tencent.mm.MMUIModeManager");
        boolean zA = eo.h.a(33);
        n nVar = f319193e;
        if (zA) {
            a3.f181960a.registerReceiver(nVar, intentFilter);
        } else {
            a3.f181960a.registerReceiver(nVar, intentFilter, 2);
        }
    }
}
