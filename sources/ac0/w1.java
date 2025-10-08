package ac0;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.events.WebviewReportPublisherIdEvent;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.v20;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import pq3.o4;

/* loaded from: classes4.dex */
public class w1 extends com.tencent.mm.sdk.event.n {
    public w1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws UnsupportedEncodingException {
        WebviewReportPublisherIdEvent webviewReportPublisherIdEvent = (WebviewReportPublisherIdEvent) iEvent;
        if (!(webviewReportPublisherIdEvent instanceof WebviewReportPublisherIdEvent)) {
            return false;
        }
        String strS = nt0.w1.s();
        ArrayList arrayList = new ArrayList();
        arrayList.add(webviewReportPublisherIdEvent.f52336g.f214316a);
        v20 v20Var = webviewReportPublisherIdEvent.f52336g;
        arrayList.add(v20Var.f214317b);
        arrayList.add(v20Var.f214318c);
        arrayList.add(v20Var.f214319d);
        arrayList.add(v20Var.f214320e);
        arrayList.add("" + v20Var.f214321f);
        arrayList.add(v20Var.f214322g);
        arrayList.add(v20Var.f214323h);
        arrayList.add("" + v20Var.f214324i);
        arrayList.add("" + v20Var.f214325j);
        arrayList.add(strS);
        arrayList.add("" + v20Var.f214326k);
        arrayList.add(v20Var.f214327l);
        PString pString = new PString();
        arrayList.add(((o4) ((cw3.k0) bv4.n0.c(cw3.k0.class))).da(v20Var.f214328m, pString));
        arrayList.add("");
        arrayList.add("");
        arrayList.add("");
        int iA = nt0.e2.a(v20Var.f214318c, v20Var.f214319d);
        int iA2 = nt0.e2.a(strS, v20Var.f214322g);
        arrayList.add("" + iA);
        arrayList.add("" + iA2);
        String strEncode = v20Var.f214329n;
        String strEncode2 = v20Var.f214330o;
        try {
            strEncode = URLEncoder.encode(strEncode, rv.f32703b);
            strEncode2 = x8.K0(strEncode2) ? "" : URLEncoder.encode(strEncode2, rv.f32703b);
        } catch (Exception e16) {
            m2.n("WvReportPublisherIdListener", e16, "", new Object[0]);
        }
        arrayList.add(strEncode);
        arrayList.add(pString.value);
        arrayList.add(strEncode2);
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String str = v20Var.f214322g;
        ((hw.a) iVar).getClass();
        arrayList.add(nt0.s1.y(str) ? "1" : "0");
        String str2 = v20Var.f214320e;
        if (str2 != null) {
            str2.replace(",", "!");
        }
        String str3 = v20Var.f214327l;
        if (str3 != null) {
            str3.replace(",", "!");
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.l(11954, arrayList);
        return true;
    }
}
