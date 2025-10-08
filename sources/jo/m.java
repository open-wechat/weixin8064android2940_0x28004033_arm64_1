package jo;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class m implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281546a = 0;

    static {
        so4.b.b(new m(), "//normsg");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        if (!vs4.c.a() || strArr.length < 2) {
            return false;
        }
        try {
            if (strArr.length >= 3) {
                Integer.valueOf(strArr[2]).intValue();
            }
        } catch (Exception unused) {
        }
        String lowerCase = strArr[1].toLowerCase();
        long jNanoTime = System.nanoTime();
        lowerCase.getClass();
        if (lowerCase.equals("testrpp")) {
            yo3.l.INSTANCE.y6(0, 1008);
            co.a.makeText(context, "info is reported.", 0).show();
        } else {
            if (!lowerCase.equals("oaid")) {
                return false;
            }
            String strQ8 = xc3.r.INSTANCE.q8();
            co.a.makeText(context, "oaid: " + strQ8, 1).show();
            m2.j("MicroMsg.NorMsgTest", "[+] oaid: %s", strQ8);
        }
        String str2 = String.format("[NorMsgTest] cmd: %s, time: %d ns.", strArr[1], Long.valueOf(System.nanoTime() - jNanoTime));
        m2.j("MicroMsg.NorMsgTest", str2, null);
        co.a.makeText(context, str2, 0).show();
        return true;
    }
}
