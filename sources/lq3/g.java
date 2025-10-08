package lq3;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public LinkedList f299297a = new LinkedList();

    public static f a(Map map, int i16, String str) {
        f fVar = new f(i16);
        String str2 = (String) map.get(str + ".title");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        fVar.f299291b = str2;
        String str3 = (String) map.get(str + ".summary");
        if (str3 == null) {
            str3 = "";
        }
        fVar.f299292c = str3;
        String str4 = str + ".thumburl";
        int i17 = 0;
        while (i17 < 100) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str4);
            sb6.append(i17 > 0 ? Integer.valueOf(i17) : "");
            String str5 = (String) map.get(sb6.toString());
            if (x8.K0(str5)) {
                break;
            }
            ((ArrayList) fVar.f299294e).add(str5);
            i17++;
        }
        if (i16 == 3) {
            String str6 = (String) map.get(str + ".h5url.link");
            if (str6 == null) {
                str6 = "";
            }
            fVar.f299293d = str6;
            String str7 = (String) map.get(str + ".h5url.title");
            if (str7 == null) {
                str7 = "";
            }
            fVar.f299295f = str7;
            String str8 = (String) map.get(str + ".h5url.username");
            fVar.f299296g = str8 != null ? str8 : "";
        } else if (i16 == 4) {
            String str9 = (String) map.get(str + ".bizprofile.username");
            if (str9 == null) {
                str9 = "";
            }
            fVar.f299293d = str9;
            String str10 = (String) map.get(str + ".bizprofile.showchat");
            fVar.f299295f = str10 != null ? str10 : "";
        } else if (i16 == 5) {
            String str11 = (String) map.get(str + ".nativepay.wx_pay_url");
            fVar.f299293d = str11 != null ? str11 : "";
        } else if (i16 == 6) {
            String str12 = (String) map.get(str + ".product.product_id");
            fVar.f299293d = str12 != null ? str12 : "";
        }
        return fVar;
    }
}
