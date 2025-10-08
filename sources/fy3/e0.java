package fy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.Map;
import pw3.x0;

/* loaded from: classes4.dex */
public class e0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$9");
        Iterator it = z.a().entrySet().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) ((Map.Entry) it.next()).getValue();
            f0Var.f234137g = x0.G();
            f0Var.f234132b.size();
            Iterator it5 = f0Var.f234133c.iterator();
            String str = "";
            String strSubstring = "";
            while (it5.hasNext()) {
                strSubstring = strSubstring + ((Integer) it5.next()) + "|";
            }
            if (strSubstring.length() >= 2) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
            String str2 = strSubstring;
            Iterator it6 = f0Var.f234134d.iterator();
            String str3 = "";
            while (it6.hasNext()) {
                str3 = str3 + ((Integer) it6.next()) + "|";
            }
            String strSubstring2 = str3.length() >= 2 ? str3.substring(0, str3.length() - 1) : str3;
            Iterator it7 = f0Var.f234135e.iterator();
            while (it7.hasNext()) {
                str = str + ((Integer) it7.next()) + "|";
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11599, Integer.valueOf(f0Var.f234131a), Integer.valueOf(f0Var.f234132b.size()), Integer.valueOf(f0Var.f234136f), Integer.valueOf(f0Var.f234137g), 0, f0Var.f234138h, Long.valueOf(f0Var.f234139i), Integer.valueOf(f0Var.f234140j), 0, 0, Integer.valueOf(f0Var.f234141k), Integer.valueOf(f0Var.f234142l), 0, str2, strSubstring2, str.length() >= 2 ? str.substring(0, str.length() - 1) : str, 0, "", Integer.valueOf(f0Var.f234143m));
        }
        z.a().clear();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$9");
    }
}
