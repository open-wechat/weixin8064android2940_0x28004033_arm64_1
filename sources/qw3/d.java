package qw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public List f340678a;

    /* renamed from: b, reason: collision with root package name */
    public List f340679b;

    /* renamed from: c, reason: collision with root package name */
    public String f340680c;

    /* renamed from: d, reason: collision with root package name */
    public String f340681d;

    /* renamed from: e, reason: collision with root package name */
    public String f340682e;

    /* renamed from: f, reason: collision with root package name */
    public int f340683f;

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketTagNode");
        try {
            StringBuilder sb6 = new StringBuilder();
            sb6.append("[");
            sb6.append("brand=");
            sb6.append(this.f340680c);
            sb6.append(", appPkg=");
            sb6.append(this.f340681d);
            sb6.append(", name=");
            sb6.append(this.f340682e);
            sb6.append(", priority=");
            sb6.append(this.f340683f);
            List list = this.f340679b;
            if (list != null && list.size() > 0) {
                sb6.append(", pkgs=");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sb6.append((String) it.next());
                    sb6.append("|");
                }
            }
            List list2 = this.f340678a;
            if (list2 != null && list2.size() > 0) {
                sb6.append(", urls=");
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    sb6.append((String) it5.next());
                    sb6.append("|");
                }
            }
            sb6.append("]");
            String string = sb6.toString();
            SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketTagNode");
            return string;
        } catch (Throwable th6) {
            m2.e("AdAppMarketTagNode", "toString exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketTagNode");
            return "";
        }
    }
}
