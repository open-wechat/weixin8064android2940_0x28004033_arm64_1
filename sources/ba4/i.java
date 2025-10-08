package ba4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f13932d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13933e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f13934f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f13935g;

    public i(m mVar, String str, String str2, boolean z16, Integer num) {
        this.f13935g = mVar;
        this.f13932d = str;
        this.f13933e = str2;
        this.f13934f = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        m mVar = this.f13935g;
        mVar.getClass();
        for (int i16 = 1; i16 <= 3; i16++) {
            String str2 = "-t " + String.valueOf(64);
            String str3 = this.f13932d;
            ArrayList arrayList = (ArrayList) o.d(new String[]{"ping", "-c 1", str2, str3});
            int size = arrayList.size();
            String str4 = this.f13933e;
            Integer num = this.f13934f;
            if (size == 2) {
                String str5 = (String) arrayList.get(0);
                if (x8.K0(str5)) {
                    m2.e("MicroMsg.MMTraceRoute", "runcommand err " + str3, null);
                    mVar.c(str4, "run command err ", num);
                } else {
                    String string = arrayList.get(1).toString();
                    if (o.c(str5) > 0) {
                        String strB = o.b(str5, true);
                        str = !x8.K0(strB) ? String.format(" %sms ", strB) : !x8.K0(string) ? String.format(" %sms ", string) : String.format("unable to get time", new Object[0]);
                    } else {
                        str = String.format(" router no response ", new Object[0]);
                    }
                    if (i16 == 3) {
                        str = str + "\n";
                    }
                    mVar.c(str4, str, num);
                }
            } else if (i16 == 3) {
                mVar.c(str4, " router no response\n", num);
            } else {
                mVar.c(str4, " router no response", num);
            }
        }
    }
}
