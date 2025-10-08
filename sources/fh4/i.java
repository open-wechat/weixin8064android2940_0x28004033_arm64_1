package fh4;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.report.service.o0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import wq4.tv6;
import wq4.uv6;

/* loaded from: classes10.dex */
public class i extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(CdnLogic.kMediaTypeExposeImage));
        arrayList.add(11003);
        arrayList.add(11035);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) throws Throwable {
        String strN = "";
        int i17 = 0;
        if (i16 == 11000) {
            String str = new String(bArr);
            try {
                strN = w6.N(str);
            } catch (IOException e16) {
                m2.n("MicroMsg.Wear.HttpLogServer", e16, "handleData", new Object[0]);
            }
            String[] strArrSplit = strN.split("\u200b\u200b");
            ArrayList arrayList = new ArrayList();
            while (i17 < strArrSplit.length) {
                arrayList.add(strArrSplit[i17]);
                if (i17 % 50 == 9) {
                    g0 g0Var = g0.INSTANCE;
                    g0Var.getClass();
                    g0Var.t("WearCrash", new o0(g0Var, arrayList));
                    arrayList.clear();
                }
                i17++;
            }
            if (arrayList.size() > 0) {
                g0 g0Var2 = g0.INSTANCE;
                g0Var2.getClass();
                g0Var2.t("WearCrash", new o0(g0Var2, arrayList));
                arrayList.clear();
            }
            w6.h(str);
        } else if (i16 == 11003) {
            String str2 = new String(bArr);
            try {
                strN = w6.N(str2);
            } catch (IOException e17) {
                m2.n("MicroMsg.Wear.HttpLogServer", e17, "handleData", new Object[0]);
            }
            String[] strArrSplit2 = strN.split("\u200b\u200b");
            int length = strArrSplit2.length;
            while (i17 < length) {
                m2.j("MicroMsg.Wear.LOG", strArrSplit2[i17], null);
                i17++;
            }
            w6.h(str2);
        } else if (i16 == 11035) {
            tv6 tv6Var = new tv6();
            try {
                tv6Var.parseFrom(bArr);
            } catch (IOException unused) {
            }
            uv6 uv6Var = com.tencent.mm.plugin.wear.model.g.fa().f171413c.f229384a;
            if (uv6Var != null) {
                g0.INSTANCE.c(tv6Var.f411107d, uv6Var.f412015e, uv6Var.f412014d, Integer.valueOf(uv6Var.f412023p), uv6Var.f412016f, tv6Var.f411108e);
            }
        }
        return null;
    }
}
