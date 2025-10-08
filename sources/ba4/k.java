package ba4;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f13939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f13940e;

    public k(m mVar, String str) {
        this.f13940e = mVar;
        this.f13939d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        String str = "-t " + String.valueOf(64);
        String str2 = this.f13939d;
        ArrayList arrayList = (ArrayList) o.d(new String[]{"ping", "-c 1", str, str2});
        int size = arrayList.size();
        m mVar = this.f13940e;
        if (size != 2) {
            mVar.c(str2, "failed to ping: \n" + str2, 0);
            return;
        }
        String str3 = (String) arrayList.get(0);
        if (x8.K0(str3)) {
            mVar.c(str2, "failed to ping: \n" + str2, 0);
            m2.e("MicroMsg.MMTraceRoute", "runcommand err", null);
            return;
        }
        int iC = o.c(str3);
        if (iC <= 0) {
            m2.e("MicroMsg.MMTraceRoute", "failed to touch server:" + str2, null);
            mVar.c(str2, "failed to touch server: " + str2 + "\n", 0);
            return;
        }
        String string = arrayList.get(1).toString();
        String strB = o.b(str3, true);
        mVar.c(str2, (!x8.K0(strB) ? String.format("server: %s, TTL: %d, Time = %sms", str2, Integer.valueOf(iC), strB) : !x8.K0(string) ? String.format("server: %s, TTL: %d, Time = %sms", str2, Integer.valueOf(iC), string) : String.format("server: %s, TTL: %d, Time = %sms", str2, Integer.valueOf(iC), Platform.UNKNOWN)) + "\n", 0);
        int i16 = (64 - iC) + 5;
        int i17 = i16 >= 0 ? i16 : 64;
        for (int i18 = 1; i18 < i17; i18++) {
            synchronized (mVar) {
                z16 = mVar.f13944a;
            }
            if (z16) {
                return;
            }
            j jVar = new j(mVar, str2, i18);
            p pVar = m.f13943j;
            if (pVar != null) {
                pVar.execute(jVar);
            }
        }
    }
}
