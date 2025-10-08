package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final q84 a(Map values, String prefix, int i16) {
        SnsMethodCalculate.markStartTimeMs("parseMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        q84 q84Var = new q84();
        String str = (String) values.get(prefix.concat(".id"));
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        q84Var.f408099d = "SlideFullCardAd_".concat(str);
        q84Var.N = true;
        q84Var.f408100e = x8.D1((String) values.get(prefix.concat(".type")), 0);
        q84Var.f408122v = x8.D1((String) values.get(prefix.concat(".subtype")), 0);
        String str2 = (String) values.get(prefix.concat(".url"));
        if (str2 == null) {
            str2 = "";
        }
        q84Var.f408102g = str2;
        q84Var.f408103h = x8.D1((String) values.get(prefix.concat(".url.$type")), 0);
        String str3 = (String) values.get(prefix.concat(".url.$md5"));
        if (str3 == null) {
            str3 = "";
        }
        q84Var.f408129y = str3;
        String str4 = (String) values.get(prefix.concat(".thumb"));
        q84Var.f408104i = str4 != null ? str4 : "";
        q84Var.f408106m = x8.D1((String) values.get(prefix.concat(".thumb.$type")), 0);
        q84Var.R = x8.B1((String) values.get(prefix.concat(".videoDuration")));
        s84 s84Var = new s84();
        s84Var.f409682e = x8.D1((String) values.get(prefix.concat(".size.$height")), 0);
        s84Var.f409681d = x8.D1((String) values.get(prefix.concat(".size.$width")), 0);
        s84Var.f409683f = x8.D1((String) values.get(prefix.concat(".size.$totalSize")), 0);
        q84Var.f408109p = s84Var;
        q84Var.Y = i16;
        SnsMethodCalculate.markEndTimeMs("parseMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
        return q84Var;
    }
}
