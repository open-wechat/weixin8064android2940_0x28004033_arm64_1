package ee4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f220763a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f220764b = 0;

    /* renamed from: c, reason: collision with root package name */
    public StringBuffer f220765c = new StringBuffer();

    public static a c(String str, int i16) {
        a aVar = new a();
        aVar.f220763a = str + "," + i16;
        return aVar;
    }

    public static a d(Intent intent) {
        int intExtra = intent.getIntExtra("WECHAT_PAY_LOG_REPORT_INDEX", -1);
        if (intExtra == -1) {
            return null;
        }
        a aVar = new a();
        aVar.f220764b = intExtra;
        String stringExtra = intent.getStringExtra("WECHAT_PAY_LOG_REPORT_DATA");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        aVar.f220765c = new StringBuffer(stringExtra);
        String stringExtra2 = intent.getStringExtra("WECHAT_PAY_LOG_REPORT_BASEIFO");
        aVar.f220763a = stringExtra2 != null ? stringExtra2 : "";
        return aVar;
    }

    public static boolean e(a aVar, Intent intent) {
        if (aVar == null) {
            return false;
        }
        intent.putExtra("WECHAT_PAY_LOG_REPORT_INDEX", aVar.f220764b);
        intent.putExtra("WECHAT_PAY_LOG_REPORT_DATA", aVar.f220765c.toString());
        intent.putExtra("WECHAT_PAY_LOG_REPORT_BASEIFO", aVar.f220763a);
        return true;
    }

    public void a(int i16, String str) {
        String str2 = String.format("{%d, %s, %d, %s},", Integer.valueOf(this.f220764b), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i16), str);
        this.f220764b++;
        m2.j("MicroMsg.PayLogReport", "test for log " + str2, null);
        this.f220765c.append(str2);
    }

    public void b(int i16, Object... objArr) {
        String string;
        if (objArr == null || objArr.length <= 0) {
            m2.s("MicroMsg.PayLogReport", "vals is null, use '' as value", null);
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            int length = objArr.length - 1;
            for (int i17 = 0; i17 < length; i17++) {
                sb6.append(String.valueOf(objArr[i17]));
                sb6.append(',');
            }
            sb6.append(String.valueOf(objArr[length]));
            string = sb6.toString();
        }
        a(i16, string);
    }
}
