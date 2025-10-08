package xg3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.core.Database;
import java.util.Map;

/* loaded from: classes.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f423514a;

    /* renamed from: b, reason: collision with root package name */
    public final int f423515b;

    public s(String str, int i16) {
        this.f423514a = null;
        this.f423515b = 100;
        m2.j("Msg.Plugin.HttpRequestCache", "HttpRequestCache constructor, path = " + str + ", maxCount = " + i16, null);
        this.f423514a = str;
        w6.v(str);
        this.f423515b = i16 <= 0 ? 100 : i16;
    }

    public void a() {
        String str = this.f423514a;
        String[] strArrB = new r6(z7.a(str)).B();
        int i16 = 0;
        if ((strArrB != null ? strArrB.length : 0) < this.f423515b) {
            return;
        }
        String[] strArrB2 = new r6(str).B();
        int length = strArrB2.length;
        r6 r6Var = null;
        long j16 = Database.DictDefaultMatchValue;
        while (i16 < length) {
            r6 r6Var2 = new r6(strArrB2[i16]);
            long jY = r6Var2.y();
            if (jY < j16) {
                j16 = jY;
            }
            i16++;
            r6Var = r6Var2;
        }
        if (r6Var.m()) {
            r6Var.l();
        }
    }

    public final String b(String str, Map map) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                stringBuffer.append(str2);
                stringBuffer.append(str3);
            }
        }
        return rj.k.g(stringBuffer.toString().getBytes());
    }
}
