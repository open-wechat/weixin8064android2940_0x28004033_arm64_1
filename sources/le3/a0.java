package le3;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes11.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f297970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f297971e;

    public a0(b0 b0Var, String str, Intent intent) {
        this.f297970d = str;
        this.f297971e = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = b0.f297974c;
        String str2 = this.f297970d;
        boolean zEquals = str.equals(str2);
        Intent intent = this.f297971e;
        if (!zEquals) {
            if (b0.f297976e.equals(str2) && a3.q()) {
                d0.a(intent.getStringExtra(b0.f297977f), intent.getStringExtra(b0.f297978g), intent.getBooleanExtra(b0.f297979h, false));
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra(b0.f297977f);
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra(b0.f297975d);
        if (x8.N0(stringArrayExtra)) {
            return;
        }
        for (String str3 : stringArrayExtra) {
            if (str3.equals(com.tencent.mm.app.z.f51272c)) {
                try {
                    r6 r6VarE = d0.e();
                    String str4 = "" + ke3.b.a("\u00ea\u00ea\u00bb\u00b6\u00aa\u00a5\u00a2\u00b3\u00b2\u00f8\u00e3") + str3 + "\n";
                    r6 r6Var = new r6(z7.a("/proc/self/smaps"));
                    b.k(r6Var);
                    b.b(r6Var, r6VarE, null, str4);
                    b0.a(a3.f181960a, stringExtra, r6VarE.o(), true);
                    return;
                } catch (Throwable th6) {
                    m2.n(d0.f297984d, th6, "Explained by code.", new Object[0]);
                    return;
                }
            }
        }
    }
}
