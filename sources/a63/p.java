package a63;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class p {
    public static ArrayList a(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.SysMsgTemplateParser", "hy: null text!!", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("\\$");
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            arrayList.add(i16 % 2 == 0 ? new o(0, strArrSplit[i16]) : new o(1, strArrSplit[i16]));
        }
        return arrayList;
    }
}
