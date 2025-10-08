package ba4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f13936d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13937e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f13938f;

    public j(m mVar, String str, int i16) {
        this.f13938f = mVar;
        this.f13936d = str;
        this.f13937e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIndexOf;
        int i16;
        int iIndexOf2;
        StringBuilder sb6 = new StringBuilder("ttl= ");
        int i17 = this.f13937e;
        sb6.append(i17);
        m2.j("MicroMsg.MMTraceRoute", sb6.toString(), null);
        m mVar = this.f13938f;
        mVar.getClass();
        String str = "-t " + String.valueOf(i17);
        String str2 = this.f13936d;
        ArrayList arrayList = (ArrayList) o.d(new String[]{"ping", "-c 1", str, str2});
        if (arrayList.size() != 2) {
            mVar.c(str2, String.format("%d : can not get roupter ip\n", Integer.valueOf(i17)), Integer.valueOf(i17 + 1));
            return;
        }
        String str3 = (String) arrayList.get(0);
        if (str3.length() == 0) {
            m2.e("MicroMsg.MMTraceRoute", "runcommand err", null);
            return;
        }
        int iIndexOf3 = str3.indexOf("From ");
        String strReplace = ((iIndexOf3 >= 0 || (iIndexOf3 = str3.indexOf("from ")) >= 0) && ((iIndexOf = str3.indexOf(" ", iIndexOf3)) >= 0 || (iIndexOf = str3.indexOf(":", iIndexOf3)) >= 0) && (iIndexOf2 = str3.indexOf(" ", (i16 = iIndexOf + 1))) >= 0) ? str3.substring(i16, iIndexOf2).replace(":", "") : null;
        if (x8.K0(strReplace)) {
            if (o.c(str3) > 0) {
                return;
            }
            String str4 = String.format("%d : can not get roupter ip\n", Integer.valueOf(i17));
            m2.e("MicroMsg.MMTraceRoute", "can not get setData ip and ttl" + str2, null);
            mVar.c(str2, str4, Integer.valueOf(i17 + 1));
            return;
        }
        if (str2.equals(strReplace)) {
            mVar.c(str2, String.format("%d : FIN %s\n\n", Integer.valueOf(i17), strReplace), Integer.valueOf(i17 + 1));
            return;
        }
        if (o.c(str3) > 0) {
            String str5 = String.format("%d : FIN %s\n\n ", Integer.valueOf(i17), strReplace);
            int i18 = i17 + 1;
            mVar.c(str2, str5, Integer.valueOf(i18));
            p pVar = m.f13943j;
            if (pVar != null) {
                pVar.execute(new i(mVar, strReplace, str2, true, Integer.valueOf(i18)));
                return;
            }
            return;
        }
        String str6 = String.format("%d : %s", Integer.valueOf(i17), strReplace);
        int i19 = i17 + 1;
        mVar.c(str2, str6, Integer.valueOf(i19));
        p pVar2 = m.f13943j;
        if (pVar2 != null) {
            pVar2.execute(new i(mVar, strReplace, str2, false, Integer.valueOf(i19)));
        }
    }
}
