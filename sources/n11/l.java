package n11;

import android.util.Base64;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.b5;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a37;
import wq4.s27;
import wq4.u07;
import wq4.v07;

/* loaded from: classes4.dex */
public class l extends a {
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        boolean z16;
        a37 a37Var = (a37) obj;
        String str3 = a37Var.f394421e;
        if (x8.K0(str3)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdIssueContact", "call[%s | %s], empty base64", str, str2);
            return Boolean.FALSE;
        }
        try {
            byte[] bArrDecode = Base64.decode(str3, 0);
            v07 v07Var = new v07();
            LinkedList linkedList = v07Var.f412145e;
            v07Var.parseFrom(bArrDecode);
            b5 b5VarG1 = h9.Pa().G1(str, "versionInfo");
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoA = null;
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoF0 = b5VarG1 == null ? null : b5VarG1.F0();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                u07 u07Var = (u07) it.next();
                if ("WxaAppVersionInfo".equals(u07Var.f411212d)) {
                    wxaAttributes$WxaVersionInfoA = WxaAttributes$WxaVersionInfo.a(u07Var.f411213e);
                }
            }
            if (wxaAttributes$WxaVersionInfoA == null) {
                o11.f.INSTANCE.b(a37Var.f394420d.f409550f, 87);
                return Boolean.FALSE;
            }
            o11.f fVar = o11.f.INSTANCE;
            fVar.b(a37Var.f394420d.f409550f, 88);
            boolean z17 = wxaAttributes$WxaVersionInfoF0 == null || wxaAttributes$WxaVersionInfoF0.f73023d < wxaAttributes$WxaVersionInfoA.f73023d;
            if (z17) {
                h9.Pa().e1(str, v07Var.f412144d, linkedList, true);
                z16 = h9.Pa().G1(str, new String[0]) != null;
                if (z16) {
                    ((i21.d) h9.Ma(i21.d.class)).G0(new i21.b(str));
                }
                fVar.b(a37Var.f394420d.f409550f, z16 ? 85 : 86);
            } else {
                fVar.b(a37Var.f394420d.f409550f, 84);
                z16 = false;
            }
            Object[] objArr = new Object[6];
            objArr[0] = str;
            objArr[1] = str2;
            objArr[2] = Integer.valueOf(wxaAttributes$WxaVersionInfoF0 == null ? -1 : wxaAttributes$WxaVersionInfoF0.f73023d);
            objArr[3] = Integer.valueOf(wxaAttributes$WxaVersionInfoA.f73023d);
            objArr[4] = Boolean.valueOf(z17);
            objArr[5] = Boolean.valueOf(z16);
            m2.j("MicroMsg.AppBrand.Predownload.CmdIssueContact", "call[%s | %s], record.ver %d, issue.ver %d, doIssue %b, issueRet %b", objArr);
            return Boolean.valueOf(z16);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.Predownload.CmdIssueContact", e16, "call[%s | %s], decode base64", str, str2);
            return Boolean.FALSE;
        }
    }

    @Override // n11.a
    public s27 d(Object obj) {
        return ((a37) obj).f394420d;
    }

    @Override // n11.a
    public String e() {
        return "CmdIssueContact";
    }
}
