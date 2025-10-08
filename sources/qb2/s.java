package qb2;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.dz5;
import wq4.u21;
import x52.nl;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: c */
    public static final r f334877c = new r(null);

    /* renamed from: a */
    public final androidx.lifecycle.j0 f334878a;

    /* renamed from: b */
    public final ArrayList f334879b;

    public s() {
        nl nlVar = nl.f420402a;
        ((Number) ((o32.g) ((oh5.n) nl.A0).getValue()).p()).intValue();
        this.f334878a = new androidx.lifecycle.j0(-1);
        this.f334879b = new ArrayList();
    }

    public final List a() {
        ArrayList arrayList = this.f334879b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((ee) obj).f334319i == 2)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List b() {
        ArrayList arrayList = this.f334879b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((ee) obj).a()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final ee c() {
        Integer num = (Integer) this.f334878a.getValue();
        if (num == null) {
            num = -1;
        }
        int iIntValue = num.intValue();
        if (iIntValue < 0) {
            return null;
        }
        ArrayList arrayList = this.f334879b;
        if (iIntValue < arrayList.size()) {
            return (ee) arrayList.get(iIntValue);
        }
        return null;
    }

    public final String d(int i16, LinkedList nameList) {
        kotlin.jvm.internal.o.g(nameList, "nameList");
        String str = "";
        int i17 = 0;
        for (Object obj : nameList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            str = str + ((String) obj);
            if (i17 < nameList.size() - 1) {
                str = str + '\u3001';
            }
            i17 = i18;
        }
        if (str.length() == 0) {
            return str;
        }
        if (i16 <= 3) {
            return str + " \u60f3\u542c";
        }
        return str + "\u2026\u7b49" + i16 + "\u4eba\u60f3\u542c";
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0147 A[Catch: Exception -> 0x020d, TryCatch #0 {Exception -> 0x020d, blocks: (B:105:0x0015, B:107:0x002a, B:108:0x0044, B:111:0x0050, B:114:0x0060, B:115:0x0098, B:117:0x009e, B:119:0x00ae, B:124:0x00bb, B:125:0x00d0, B:126:0x00d8, B:128:0x00e0, B:129:0x00e6, B:131:0x00ec, B:133:0x00f4, B:135:0x0100, B:140:0x010b, B:142:0x0113, B:143:0x0117, B:146:0x011c, B:149:0x0126, B:175:0x01c2, B:177:0x01d9, B:157:0x013f, B:159:0x0147, B:160:0x014b, B:162:0x0151, B:165:0x015e, B:168:0x0166, B:173:0x01be), top: B:182:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.util.List r35, java.lang.String r36, di5.l r37) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.s.e(java.util.List, java.lang.String, di5.l):void");
    }

    public final void f(u21 resp, Context context) {
        ArrayList<ee> arrayList;
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = 1;
        try {
            LinkedList<dz5> list = resp.getList(1);
            int i17 = 0;
            if (list != null) {
                arrayList = new ArrayList(ph5.d0.q(list, 10));
                for (dz5 dz5Var : list) {
                    String string = dz5Var.getString(i17);
                    if (string == null) {
                        string = "";
                    }
                    String str = string;
                    long j16 = dz5Var.getLong(i16);
                    int integer = dz5Var.getInteger(3);
                    LinkedList list2 = dz5Var.getList(2);
                    kotlin.jvm.internal.o.f(list2, "getRequest_member_names(...)");
                    arrayList.add(new ee(str, j16, 3, false, false, false, false, d(integer, list2), dz5Var.getInteger(4), 120, null));
                    i16 = 1;
                    i17 = 0;
                }
            } else {
                arrayList = null;
            }
            String string2 = resp.getString(2);
            ArrayList arrayList2 = this.f334879b;
            arrayList2.clear();
            androidx.lifecycle.j0 j0Var = this.f334878a;
            if (arrayList != null) {
                for (ee eeVar : arrayList) {
                    if (kotlin.jvm.internal.o.b(eeVar.f334311a, string2)) {
                        if (eeVar.f334311a.length() > 0) {
                            eeVar.f334313c = 4;
                        }
                    }
                }
                arrayList2.addAll(arrayList);
                int i18 = 0;
                for (Object obj : arrayList2) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    if (kotlin.jvm.internal.o.b(((ee) obj).f334311a, string2)) {
                        j0Var.postValue(Integer.valueOf(i18));
                    }
                    i18 = i19;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "updateMusicInfo curSong:" + string2 + ", curPlayPos:" + j0Var.getValue() + ", size:" + arrayList2.size(), null);
            f334877c.a(arrayList2, "updateMusicInfo", true);
        } catch (Exception e16) {
            ah0.z.a(np2.b.f313277b, "updateMusicInfo", false, null, null, false, false, null, 124, null);
            j42.c.a(e16, "FinderLiveAnchorMusicData updateMusicInfo");
        }
    }
}
