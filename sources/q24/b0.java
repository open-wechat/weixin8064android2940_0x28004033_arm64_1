package q24;

import com.tencent.mm.sdk.platformtools.m2;
import gl.kb;
import ht4.i0;
import ht4.l0;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class b0 extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f332674f = {l0.getCreateSQLs(q.V, "VoiceRemindInfo")};

    /* renamed from: g, reason: collision with root package name */
    public static long f332675g = 0;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f332676d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f332677e;

    public b0(i0 i0Var) {
        super(i0Var, q.V, "VoiceRemindInfo", kb.f250619y);
        this.f332677e = new HashMap();
        this.f332676d = i0Var;
    }

    public static String x0(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = new SimpleDateFormat("ssHHmmMMddyy").format(new Date(jCurrentTimeMillis));
        if (str != null && str.length() > 1) {
            str2 = str2 + rj.k.g(str.getBytes()).substring(0, 7);
        }
        String str3 = str2 + (jCurrentTimeMillis % 10000);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str3);
        long j16 = f332675g;
        f332675g = 1 + j16;
        sb6.append(j16);
        return sb6.toString();
    }

    public boolean e(String str) {
        nh5.a.g(null, str.length() > 0);
        if (this.f332676d.delete("VoiceRemindInfo", "filename= ?", new String[]{str}) <= 0) {
            m2.s("MicroMsg.VoiceRemindStorage", "delete failed, no such file:".concat(str), null);
        }
        return true;
    }
}
