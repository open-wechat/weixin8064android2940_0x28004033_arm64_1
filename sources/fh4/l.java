package fh4;

import com.tencent.mm.plugin.wear.model.a0;
import com.tencent.mm.plugin.wear.model.b0;
import com.tencent.mm.plugin.wear.model.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import nt0.b2;
import nt0.n8;
import wq4.gw6;

/* loaded from: classes10.dex */
public class l extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11011);
        arrayList.add(11010);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) {
        if (i16 == 11010) {
            gw6 gw6Var = new gw6();
            try {
                gw6Var.parseFrom(bArr);
            } catch (IOException unused) {
            }
            b0 b0VarMa = com.tencent.mm.plugin.wear.model.g.ma();
            String str = gw6Var.f400347d;
            int i17 = gw6Var.f400348e;
            synchronized (b0VarMa) {
                if (b0VarMa.f171380a.containsKey(str)) {
                    a0 a0Var = (a0) b0VarMa.f171380a.get(str);
                    a0Var.f171377e = z.IGNORE;
                    a0Var.f171376d = i17;
                    m2.j("MicroMsg.Wear.WearNotificationMap", "Update ignore success, notification=%s", a0Var);
                }
            }
            return null;
        }
        if (i16 == 11011) {
            String str2 = "";
            try {
                str2 = new String(bArr, "utf8");
            } catch (UnsupportedEncodingException unused2) {
            }
            d3 d3VarN = ((o3) n8.b().r()).n(str2, true);
            if (d3.E4(str2)) {
                d3 d3VarN2 = ((o3) n8.b().r()).n(str2, true);
                d3VarN2.M2(0);
                ((o3) n8.b().r()).o0(str2, d3VarN2);
                ((lv0.b0) n8.b().x()).f(new mm.a(str2, 0, 0));
            } else {
                b2.m0(d3VarN, true);
            }
            dh4.a.b(4, 0);
        }
        return null;
    }
}
