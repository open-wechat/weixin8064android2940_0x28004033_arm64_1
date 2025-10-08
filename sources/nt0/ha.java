package nt0;

import java.util.Map;

/* loaded from: classes7.dex */
public class ha extends kv0.c {
    @Override // kv0.c
    public boolean b() {
        Map map = this.f294188a;
        if (map == null || !this.f294191d.equals("reportbizlocation")) {
            return false;
        }
        String str = (String) map.get(".sysmsg.reportbizlocation.text");
        String str2 = (String) map.get(".sysmsg.reportbizlocation.link.text");
        String str3 = str + str2;
        this.f294194g.add(str2);
        this.f294195h.addFirst(Integer.valueOf(str3.length() - str2.length()));
        this.f294196i.add(Integer.valueOf(str3.length()));
        this.f294190c = str3;
        return false;
    }
}
