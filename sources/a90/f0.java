package a90;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes11.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f1703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f1704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f1705f;

    public f0(p0 p0Var, Intent intent, String str) {
        this.f1705f = p0Var;
        this.f1703d = intent;
        this.f1704e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = this.f1703d;
        if (intent == null) {
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("geta8key_username");
            String stringExtra2 = intent.getStringExtra("msgUsername");
            String stringExtra3 = intent.getStringExtra("preChatName");
            String stringExtra4 = intent.getStringExtra("rawUrl");
            int intExtra = intent.getIntExtra("geta8key_scene", 0);
            hs6 hs6Var = new hs6();
            byte[] bArrL = com.tencent.mm.normsg.j.l(stringExtra, stringExtra2, stringExtra3, stringExtra4, this.f1704e, intExtra);
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrL);
            hs6Var.f401020v = nh5Var;
            this.f1705f.da(540999710, hs6Var.toByteArray(), false);
            m2.j("MicroMsg.SecInfoReporterImpl", "report wssi suc", null);
        } catch (Throwable th6) {
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report wssf error, msg:" + th6, null);
        }
    }
}
