package rn0;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Map;
import wq4.q06;
import wq4.s06;

/* loaded from: classes4.dex */
public class m extends h {
    @Override // rn0.h
    public h a() {
        return new m();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        if (!x8.K0(qVar.f347415d)) {
            String strReplace = qVar.V1;
            s06 s06Var = new s06();
            if (strReplace != null) {
                try {
                    s06Var.parseFrom(Base64.decode(strReplace, 0));
                } catch (Exception e16) {
                    m2.n("MicroMsg.AppContentStatExtStrPiece", e16, "", new Object[0]);
                }
            }
            q06 q06Var = new q06();
            s06Var.f409492f = q06Var;
            q06Var.f407875d = qVar.f347415d;
            try {
                strReplace = Base64.encodeToString(s06Var.toByteArray(), 0).replace("\n", "");
            } catch (IOException e17) {
                m2.n("MicroMsg.AppContentStatExtStrPiece", e17, "", new Object[0]);
            }
            qVar.V1 = strReplace;
        }
        sb6.append("<statextstr>" + x8.p(qVar.V1) + "</statextstr>");
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
    }
}
