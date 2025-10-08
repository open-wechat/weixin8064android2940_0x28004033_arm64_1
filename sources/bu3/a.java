package bu3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.sdk.platformtools.x8;
import pw3.x0;

/* loaded from: classes4.dex */
public class a extends com.tencent.mm.plugin.sns.ad.landingpage.component.comp.c {
    public a(SnsInfo snsInfo, int i16, String str, AdClickActionInfo adClickActionInfo) {
        super(i16, str);
        this.f153045h = 1;
        if (snsInfo != null) {
            String uxinfo = snsInfo.getUxinfo();
            boolean z16 = x8.f182599a;
            this.f153039b = uxinfo == null ? "" : uxinfo;
            this.f153038a = x0.V(snsInfo);
            if (snsInfo.getAdXml() != null) {
                String str2 = snsInfo.getAdXml().adExtInfo;
                this.f153040c = str2 == null ? "" : str2;
                if (adClickActionInfo != null) {
                    String str3 = adClickActionInfo.R;
                    this.f153041d = str3 == null ? "" : str3;
                    String str4 = adClickActionInfo.S;
                    this.f153042e = str4 != null ? str4 : "";
                }
            }
        }
    }
}
