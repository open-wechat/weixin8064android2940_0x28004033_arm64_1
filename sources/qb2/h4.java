package qb2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.cg1;
import wq4.fg1;
import wq4.fv1;
import wq4.l52;
import wq4.o76;
import wq4.pw4;
import wq4.x60;

/* loaded from: classes3.dex */
public final class h4 {

    /* renamed from: a */
    public String f334434a;

    /* renamed from: b */
    public final long f334435b;

    /* renamed from: c */
    public int f334436c;

    /* renamed from: d */
    public int f334437d;

    /* renamed from: e */
    public int f334438e;

    /* renamed from: f */
    public final List f334439f;

    /* renamed from: g */
    public int f334440g;

    /* renamed from: h */
    public int f334441h;

    /* renamed from: i */
    public String f334442i;

    /* renamed from: j */
    public List f334443j;

    /* renamed from: k */
    public l52 f334444k;

    /* renamed from: l */
    public cg1 f334445l;

    /* renamed from: m */
    public int f334446m;

    /* renamed from: n */
    public int f334447n;

    /* renamed from: o */
    public int f334448o;

    /* renamed from: p */
    public final String f334449p;

    public h4(String str, long j16, int i16, int i17, int i18, List list, int i19, int i26, String str2, List list2, l52 l52Var, cg1 cg1Var, int i27, int i28, int i29, int i36, kotlin.jvm.internal.i iVar) {
        List playerInfo;
        List battleTeams;
        String str3 = (i36 & 1) != 0 ? null : str;
        long j17 = (i36 & 2) != 0 ? 0L : j16;
        int i37 = (i36 & 4) != 0 ? 0 : i16;
        int i38 = (i36 & 8) != 0 ? 0 : i17;
        int i39 = (i36 & 16) != 0 ? 0 : i18;
        if ((i36 & 32) != 0) {
            playerInfo = Collections.synchronizedList(new ArrayList());
            kotlin.jvm.internal.o.f(playerInfo, "synchronizedList(...)");
        } else {
            playerInfo = list;
        }
        int i46 = (i36 & 64) != 0 ? 1 : i19;
        int i47 = (i36 & 128) != 0 ? 0 : i26;
        String str4 = (i36 & 256) != 0 ? null : str2;
        if ((i36 & 512) != 0) {
            battleTeams = Collections.synchronizedList(new ArrayList());
            kotlin.jvm.internal.o.f(battleTeams, "synchronizedList(...)");
        } else {
            battleTeams = list2;
        }
        l52 l52Var2 = (i36 & 1024) != 0 ? null : l52Var;
        cg1 cg1Var2 = (i36 & 2048) != 0 ? null : cg1Var;
        int i48 = (i36 & 4096) != 0 ? 0 : i27;
        int i49 = (i36 & 8192) != 0 ? 0 : i28;
        int i56 = (i36 & 16384) != 0 ? 0 : i29;
        kotlin.jvm.internal.o.g(playerInfo, "playerInfo");
        kotlin.jvm.internal.o.g(battleTeams, "battleTeams");
        this.f334434a = str3;
        this.f334435b = j17;
        this.f334436c = i37;
        this.f334437d = i38;
        this.f334438e = i39;
        this.f334439f = playerInfo;
        this.f334440g = i46;
        this.f334441h = i47;
        this.f334442i = str4;
        this.f334443j = battleTeams;
        this.f334444k = l52Var2;
        this.f334445l = cg1Var2;
        this.f334446m = i48;
        this.f334447n = i49;
        this.f334448o = i56;
        this.f334449p = "Finder.FinderLiveBattleData";
    }

    public final xd2.k a() {
        List<xd2.k> list = this.f334439f;
        synchronized (list) {
            for (xd2.k kVar : list) {
                if (kVar.f422678h) {
                    return kVar;
                }
            }
            return null;
        }
    }

    public final String b(int i16, com.tencent.mm.protobuf.g gVar) {
        if (i16 != 1) {
            return "";
        }
        fg1 fg1Var = new fg1();
        if (gVar != null) {
            try {
                fg1Var.parseFrom(gVar.f181696a);
            } catch (IOException unused) {
            }
        }
        String string = fg1Var.getString(0);
        return string == null ? "" : string;
    }

    public final xd2.k c(String str) {
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f334449p, "getOtherBattleUser userName:" + str, null);
        List list = this.f334439f;
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.k) next).f422671a, str)) {
                    obj = next;
                    break;
                }
            }
        }
        return (xd2.k) obj;
    }

    public final xd2.k d(xd2.p user) {
        kotlin.jvm.internal.o.g(user, "user");
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        List<xd2.k> list = this.f334439f;
        synchronized (list) {
            for (xd2.k kVar : list) {
                String str = kVar.f422671a;
                if (str == null) {
                    str = "";
                }
                map.put(str, kVar);
                String str2 = kVar.f422672b;
                if (str2 == null) {
                    str2 = "";
                }
                map2.put(str2, kVar);
            }
        }
        String str3 = user.f422719a;
        if (str3 == null) {
            str3 = "";
        }
        if (map2.get(str3) != null) {
            String str4 = user.f422719a;
            if (str4 == null) {
                str4 = "";
            }
            return (xd2.k) map2.get(str4);
        }
        String str5 = user.f422721c;
        if (str5 == null) {
            str5 = "";
        }
        if (map.get(str5) != null) {
            String str6 = user.f422721c;
            if (str6 == null) {
                str6 = "";
            }
            return (xd2.k) map.get(str6);
        }
        HashMap map3 = new HashMap();
        Iterator it = this.f334443j.iterator();
        while (it.hasNext()) {
            LinkedList<o76> list2 = ((fv1) it.next()).getList(0);
            kotlin.jvm.internal.o.f(list2, "getMembers(...)");
            for (o76 o76Var : list2) {
                String string = o76Var.getString(1);
                if (string == null) {
                    string = "";
                }
                String string2 = o76Var.getString(0);
                if (string2 == null) {
                    string2 = "";
                }
                map3.put(string, string2);
            }
        }
        String str7 = (String) map3.get(user.f422719a);
        if (str7 == null) {
            str7 = "";
        }
        return (xd2.k) map.get(str7);
    }

    public final xd2.k e(String str) {
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f334449p, "getSelfBattleUser anchorUsername:" + str, null);
        List list = this.f334439f;
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.k) next).f422671a, str)) {
                    obj = next;
                    break;
                }
            }
        }
        return (xd2.k) obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return kotlin.jvm.internal.o.b(this.f334434a, h4Var.f334434a) && this.f334435b == h4Var.f334435b && this.f334436c == h4Var.f334436c && this.f334437d == h4Var.f334437d && this.f334438e == h4Var.f334438e && kotlin.jvm.internal.o.b(this.f334439f, h4Var.f334439f) && this.f334440g == h4Var.f334440g && this.f334441h == h4Var.f334441h && kotlin.jvm.internal.o.b(this.f334442i, h4Var.f334442i) && kotlin.jvm.internal.o.b(this.f334443j, h4Var.f334443j) && kotlin.jvm.internal.o.b(this.f334444k, h4Var.f334444k) && kotlin.jvm.internal.o.b(this.f334445l, h4Var.f334445l) && this.f334446m == h4Var.f334446m && this.f334447n == h4Var.f334447n && this.f334448o == h4Var.f334448o;
    }

    public final boolean f() {
        return this.f334446m == 0;
    }

    public final boolean g() {
        return this.f334446m == 3;
    }

    public final boolean h() {
        return this.f334438e == 2;
    }

    public int hashCode() {
        String str = this.f334434a;
        int iHashCode = (((((((((((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.f334435b)) * 31) + Integer.hashCode(this.f334436c)) * 31) + Integer.hashCode(this.f334437d)) * 31) + Integer.hashCode(this.f334438e)) * 31) + this.f334439f.hashCode()) * 31) + Integer.hashCode(this.f334440g)) * 31) + Integer.hashCode(this.f334441h)) * 31;
        String str2 = this.f334442i;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f334443j.hashCode()) * 31;
        l52 l52Var = this.f334444k;
        int iHashCode3 = (iHashCode2 + (l52Var == null ? 0 : l52Var.hashCode())) * 31;
        cg1 cg1Var = this.f334445l;
        return ((((((iHashCode3 + (cg1Var != null ? cg1Var.hashCode() : 0)) * 31) + Integer.hashCode(this.f334446m)) * 31) + Integer.hashCode(this.f334447n)) * 31) + Integer.hashCode(this.f334448o);
    }

    public final boolean i() {
        return this.f334438e == 3;
    }

    public final boolean j() {
        List list = this.f334439f;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((xd2.k) it.next()).f422679i > 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean k() {
        int i16 = this.f334446m;
        return i16 == 1 || i16 == 2;
    }

    public final void l(int i16) {
        this.f334438e = 3;
        this.f334437d = i16;
        com.tencent.mm.sdk.platformtools.m2.j(this.f334449p, "transEnd endResult: " + i16, null);
    }

    public final void m(List remotePlayerInfo) {
        kotlin.jvm.internal.o.g(remotePlayerInfo, "remotePlayerInfo");
        ArrayList arrayList = new ArrayList();
        Iterator it = remotePlayerInfo.iterator();
        while (it.hasNext()) {
            pw4 pw4Var = (pw4) it.next();
            com.tencent.mm.sdk.platformtools.m2.j(this.f334449p, "updatePlayerInfo remotePlayerInfo:[" + pw4Var.getString(0) + ", " + pw4Var.getLong(1) + ", " + pw4Var.getInteger(2) + ", count: " + pw4Var.getLong(7) + " userId: " + pw4Var.getString(10) + " username: " + pw4Var.getString(0) + " boardKey: " + pw4Var.getString(8) + "] boardType: " + pw4Var.getInteger(9), null);
            arrayList.add(new xd2.k(pw4Var.getString(0), pw4Var.getString(10), pw4Var.getLong(1), pw4Var.getInteger(2), pw4Var.getBoolean(3), (x60) pw4Var.getCustom(4), pw4Var.getLong(5), pw4Var.getBoolean(6), pw4Var.getLong(7), pw4Var.getString(8), pw4Var.getInteger(9)));
        }
        List list = this.f334439f;
        list.clear();
        list.addAll(arrayList);
    }

    public String toString() {
        return "FinderLiveBattleData(battleId=" + this.f334434a + ", battleSeq=" + this.f334435b + ", leftTime=" + this.f334436c + ", battleResult=" + this.f334437d + ", battleStatus=" + this.f334438e + ", playerInfo=" + this.f334439f + ", battleMode=" + this.f334440g + ", battleWinWay=" + this.f334441h + ", battleSelectGift=" + this.f334442i + ", battleTeams=" + this.f334443j + ", templateInfo=" + this.f334444k + ", extraInfo=" + this.f334445l + ", battleScope=" + this.f334446m + ", battleDuration=" + this.f334447n + ", battleLayout=" + this.f334448o + ')';
    }
}
