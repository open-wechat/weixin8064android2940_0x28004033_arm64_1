package tq4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class wg {

    /* renamed from: a, reason: collision with root package name */
    public int f366690a;

    /* renamed from: b, reason: collision with root package name */
    public int f366691b;

    /* renamed from: c, reason: collision with root package name */
    public String f366692c;

    /* renamed from: d, reason: collision with root package name */
    public String f366693d;

    public wg() {
        this.f366690a = 0;
        this.f366691b = 80;
        this.f366692c = "";
        this.f366693d = "";
    }

    public static wg a(String str) {
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length < 4) {
            return null;
        }
        wg wgVar = new wg();
        try {
            wgVar.f366690a = com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[0], 0);
            String str2 = strArrSplit[1];
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            wgVar.f366692c = str2;
            wgVar.f366691b = com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[2], 0);
            String str4 = strArrSplit[3];
            if (str4 != null) {
                str3 = str4;
            }
            wgVar.f366693d = str3;
            return wgVar;
        } catch (NumberFormatException e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMBuiltInIP", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return null;
        }
    }

    public static vg b(String str) {
        int[] iArr;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            iArr = null;
        } else {
            String[] strArrSplit = str.split(":");
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                if (str2 != null && str2.length() > 0) {
                    try {
                        arrayList.add(Integer.valueOf(Integer.valueOf(str2).intValue()));
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Util", e16, "", new Object[0]);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Util", "invalid port num, ignore", null);
                    }
                }
            }
            int size = arrayList.size();
            iArr = new int[size];
            for (int i16 = 0; i16 < size; i16++) {
                iArr[i16] = ((Integer) arrayList.get(i16)).intValue();
            }
        }
        return new vg(null, iArr);
    }

    public static String c(List list) {
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ((wg) it.next()).toString() + "|";
        }
        return str;
    }

    public static List d(String str) {
        LinkedList linkedList = new LinkedList();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return linkedList;
        }
        try {
            for (String str2 : str.split("\\|")) {
                wg wgVarA = a(str2);
                if (wgVarA != null) {
                    linkedList.add(wgVarA);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMBuiltInIP", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
        return linkedList;
    }

    public String toString() {
        return this.f366690a + "," + this.f366692c + "," + this.f366691b + "," + this.f366693d;
    }

    public wg(int i16, String str, int i17, String str2) {
        this.f366690a = i16;
        this.f366692c = str;
        this.f366691b = i17;
        this.f366693d = str2;
    }
}
