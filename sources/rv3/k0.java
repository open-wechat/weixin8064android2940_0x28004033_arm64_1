package rv3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes4.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    public String f350118a;

    /* renamed from: b, reason: collision with root package name */
    public String f350119b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f350120c = new ArrayList();

    public static k0 a(Map map, String str) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionLabeInfo");
        String str3 = (String) map.get(str + ".title");
        if (TextUtils.isEmpty(str3)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionLabeInfo");
            return null;
        }
        k0 k0Var = new k0();
        k0Var.f350118a = str3;
        x8.C1((String) map.get(str + ".interactionType"));
        String str4 = (String) map.get(str + ".themeColor");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) map.get(str + ".themeColorAlpha");
        if (str5 == null) {
            str5 = "";
        }
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
            str4 = String.format("#%02x%s", Integer.valueOf((int) (x8.A1(str5) * 255.0d)), str4.substring(1));
        }
        k0Var.f350119b = str4;
        String str6 = str + ".rollingLabels.item";
        int i16 = 0;
        while (true) {
            if (i16 != 0) {
                str2 = str6 + i16;
            } else {
                str2 = str6;
            }
            String str7 = (String) map.get(str2);
            if (str7 == null) {
                str7 = "";
            }
            if (TextUtils.isEmpty(str7)) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionLabeInfo");
                return k0Var;
            }
            k0Var.f350120c.add(str7);
            i16++;
        }
    }
}
