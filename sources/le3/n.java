package le3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public class n extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f297994a = y9.a();

    /* renamed from: b, reason: collision with root package name */
    public static final String f297995b = "action" + o.f298000e;

    /* renamed from: c, reason: collision with root package name */
    public static final String f297996c = ke3.b.a("\u00b5\u00b4\u00a8\u00a3\u00a4\u00b1\u00b0");

    /* renamed from: d, reason: collision with root package name */
    public static final String f297997d = ke3.b.a("\u00ad\u00ad\u00a9\u00a3\u0098\u00b0\u00a0\u00b6\u00ab");

    /* renamed from: e, reason: collision with root package name */
    public static n f297998e = null;

    public static void a(Context context, String str) {
        Intent intent = new Intent(f297995b);
        intent.putExtra("op", 3);
        intent.putExtra(f297997d, str);
        intent.setPackage(a3.f181961b);
        context.sendBroadcast(intent, f297994a);
    }

    public void finalize() throws Throwable {
        try {
            a3.f181960a.unregisterReceiver(this);
        } catch (Throwable unused) {
        }
        super.finalize();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (!f297995b.equals(action)) {
            m2.e(o.f297999d, "[-] Explained by src 12: %s", action);
            return;
        }
        int intExtra = intent.getIntExtra("op", 0);
        String str = f297996c;
        if (intExtra == 1) {
            String stringExtra = intent.getStringExtra(str);
            if (TextUtils.isEmpty(stringExtra)) {
                m2.e(o.f297999d, "[-] Explained by src 13.", null);
                return;
            }
            if (stringExtra.equals(com.tencent.mm.app.z.f51272c)) {
                try {
                    r6 r6VarI = b.i(stringExtra);
                    r6 r6VarC = b.c(stringExtra.replace(':', '-') + "-" + ke3.b.a("\u00ad\u00a0\u00b2\u00b0"), ".zip");
                    b.b(r6VarI, r6VarC, null, null);
                    a(context, r6VarC.o());
                    return;
                } catch (Throwable th6) {
                    m2.n(o.f297999d, th6, "[-] Explained by src 14: %s", stringExtra);
                    return;
                }
            }
            return;
        }
        if (intExtra != 2) {
            if (intExtra != 3) {
                m2.e(o.f297999d, "[-] Unknown op: %s", Integer.valueOf(intExtra));
                return;
            }
            if (a3.q()) {
                String stringExtra2 = intent.getStringExtra(f297997d);
                if (stringExtra2 == null || stringExtra2.isEmpty()) {
                    m2.e(o.f297999d, "[-] Explained by src 17: %s", stringExtra2);
                    return;
                }
                try {
                    o.a(new r6(z7.a(stringExtra2)));
                    return;
                } catch (Throwable th7) {
                    m2.n(o.f297999d, th7, "[-] Explained by src 18.", new Object[0]);
                    return;
                }
            }
            return;
        }
        String stringExtra3 = intent.getStringExtra(str);
        if (TextUtils.isEmpty(stringExtra3)) {
            m2.e(o.f297999d, "[-] Explained by src 15.", null);
            return;
        }
        if (stringExtra3.equals(com.tencent.mm.app.z.f51272c)) {
            try {
                r6 r6VarJ = b.j(stringExtra3);
                r6 r6VarC2 = b.c(stringExtra3.replace(':', '-') + "-" + ke3.b.a("\u00b4\u00ad\u00a0\u00b2\u00b0"), ".zip");
                b.b(r6VarJ, r6VarC2, null, null);
                a(context, r6VarC2.o());
            } catch (Throwable th8) {
                m2.n(o.f297999d, th8, "[-] Explained by src 16: %s", stringExtra3);
            }
        }
    }
}
