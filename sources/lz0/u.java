package lz0;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import nt0.w1;
import nt0.x1;
import p53.u0;

/* loaded from: classes4.dex */
public class u implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ w f301460a;

    public u(w wVar) {
        this.f301460a = wVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        String strReplace;
        h65.c cVar = (h65.c) obj;
        p pVar = this.f301460a.f301462a;
        String str = (String) cVar.a(0);
        boolean z16 = true;
        String str2 = (String) cVar.a(1);
        String str3 = (String) cVar.a(2);
        String strB = pVar.f430116o.b("chatroom");
        String strB2 = pVar.f430116o.b("bill_no");
        synchronized (iz0.o.class) {
            if (!x8.K0(str2) && !x8.K0(strB2) && !x8.K0(str)) {
                kz0.a aVarX0 = fz0.e.fa().x0(str);
                Object[] objArr = new Object[5];
                objArr[0] = str2;
                objArr[1] = strB;
                objArr[2] = str;
                objArr[3] = aVarX0;
                if (aVarX0 == null || !aVarX0.field_insertmsg) {
                    z16 = false;
                }
                objArr[4] = Boolean.valueOf(z16);
                m2.j("MicroMsg.AAUtil", "insertPayMsgAfterPaySucc, launcherUsername: %s, chatroom: %s, payMsgId: %s, record: %s, insertmsg: %s", objArr);
                if (aVarX0 == null || !aVarX0.field_insertmsg) {
                    String str4 = "weixin://weixinnewaa/opendetail?billno=" + strB2 + "&launcherusername=" + str2;
                    if (x8.K0(str3)) {
                        m2.j("MicroMsg.AAUtil", "empty msgxml, insert local msgcontent", null);
                        String str5 = oj.C() ? "#7D90A9" : "#576B95";
                        if (str2.equals(w1.s())) {
                            strReplace = a3.f181960a.getString(R.string.hgf, str4, str5);
                        } else {
                            ((o53.a) ((u0) n0.c(u0.class))).getClass();
                            strReplace = a3.f181960a.getString(R.string.hgg, x1.d(str2, strB), str5, str4);
                        }
                    } else {
                        strReplace = str3.replace("\"#037AFF\"", "\"" + (oj.C() ? "#7D90A9" : "#576B95") + "\"");
                    }
                    iz0.o.n(strReplace, strB, aVarX0, str, false);
                }
            }
        }
        return null;
    }
}
