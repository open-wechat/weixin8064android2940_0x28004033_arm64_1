package com.tencent.mm.network;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.r8;
import wq4.nh5;
import wq4.pn3;
import wq4.qn3;
import wq4.rn3;
import wq4.sn3;
import wq4.xb;

/* loaded from: classes11.dex */
public class AccInfo extends q implements o, Parcelable {
    public static final Parcelable.Creator<AccInfo> CREATOR = new a();
    public i A;
    public String B;
    public boolean C;

    /* renamed from: e */
    public String f67773e;

    /* renamed from: f */
    public byte[] f67774f;

    /* renamed from: g */
    public byte[] f67775g;

    /* renamed from: h */
    public byte[] f67776h;

    /* renamed from: i */
    public long f67777i;

    /* renamed from: m */
    public byte[] f67778m;

    /* renamed from: n */
    public int f67779n;

    /* renamed from: o */
    public final f f67780o;

    /* renamed from: p */
    public byte[] f67781p;

    /* renamed from: q */
    public boolean f67782q;

    /* renamed from: r */
    public String f67783r;

    /* renamed from: s */
    public Map f67784s;

    /* renamed from: t */
    public Map f67785t;

    /* renamed from: u */
    public Map f67786u;

    /* renamed from: v */
    public final Map f67787v;

    /* renamed from: w */
    public int f67788w;

    /* renamed from: x */
    public List f67789x;

    /* renamed from: y */
    public Map f67790y;

    /* renamed from: z */
    public Map f67791z;

    public AccInfo(Parcel parcel) {
        this.f67780o = null;
        this.f67782q = false;
        this.f67784s = new ConcurrentHashMap();
        this.f67785t = new ConcurrentHashMap();
        this.f67786u = new ConcurrentHashMap();
        this.f67787v = new ConcurrentHashMap();
        this.f67788w = -1;
        this.f67789x = new ArrayList();
        this.f67790y = new ConcurrentHashMap();
        this.f67791z = new ConcurrentHashMap();
        this.A = new i();
        this.C = false;
        this.f67773e = parcel.readString();
        this.f67774f = parcel.createByteArray();
        this.f67775g = parcel.createByteArray();
        this.f67776h = parcel.createByteArray();
        this.f67778m = parcel.createByteArray();
        this.f67779n = parcel.readInt();
        this.f67781p = parcel.createByteArray();
        this.f67782q = parcel.readByte() != 0;
        this.C = parcel.readByte() != 0;
        this.f67783r = parcel.readString();
        int i16 = parcel.readInt();
        for (int i17 = 0; i17 < i16; i17++) {
            this.f67784s.put(parcel.readString(), parcel.createByteArray());
        }
        try {
            int i18 = parcel.readInt();
            for (int i19 = 0; i19 < i18; i19++) {
                this.f67785t.put(Integer.valueOf(parcel.readInt()), (sn3) new sn3().parseFrom(parcel.createByteArray()));
            }
            int i26 = parcel.readInt();
            for (int i27 = 0; i27 < i26; i27++) {
                this.f67786u.put((pn3) new pn3().parseFrom(parcel.createByteArray()), (AxAuthData) parcel.readParcelable(AxAuthData.class.getClassLoader()));
            }
            this.f67789x = parcel.createStringArrayList();
            int i28 = parcel.readInt();
            for (int i29 = 0; i29 < i28; i29++) {
                this.f67790y.put(parcel.readString(), Integer.valueOf(parcel.readInt()));
            }
            int i36 = parcel.readInt();
            for (int i37 = 0; i37 < i36; i37++) {
                this.f67791z.put(parcel.readString(), Integer.valueOf(parcel.readInt()));
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AccInfo", e16, "", new Object[0]);
        }
        this.A.f67906b = parcel.readString();
        this.A.f67905a = parcel.readString();
        this.B = parcel.readString();
        this.f67777i = parcel.readLong();
    }

    public void D0(String str, String str2) {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "saveBackUpCgiSignKeys " + str.length() + " " + str2.length(), null);
            i iVar = this.A;
            iVar.f67906b = str;
            iVar.f67905a = str2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfo", e16.getLocalizedMessage(), null);
        }
    }

    public String[] F() {
        String[] strArr = new String[2];
        i iVar = this.A;
        if (iVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfo", "no find cgi sign keys", null);
            return strArr;
        }
        strArr[0] = iVar.f67906b;
        strArr[1] = iVar.f67905a;
        return strArr;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public int I(String str) {
        if (this.f67790y.containsKey(str)) {
            return ((Integer) this.f67790y.get(str)).intValue();
        }
        return 0;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public int J0(String str) {
        if (this.f67791z.containsKey(str)) {
            return ((Integer) this.f67791z.get(str)).intValue();
        }
        return 0;
    }

    public void K0(int i16, boolean z16, long j16) {
        long j17 = this.f67777i;
        if (j16 != j17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AccInfo", "setAxAuthRequesting timestamp mismatch, need:%s, income:%s", Long.valueOf(j17), Long.valueOf(j16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "setAxAuthRequesting, bussType:%s, requesting:%s, axAuthRequestingCount:%s, timestamp:%s", Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(this.f67788w), Long.valueOf(j16));
        if (z16) {
            ((ConcurrentHashMap) this.f67787v).put(Integer.valueOf(i16), Boolean.valueOf(z16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "after %s will reset axAuthRequesting %s", 900000L, Integer.valueOf(i16));
            ((rd5.t0) rd5.t0.f344539d).k(new AccInfo$$d(this, i16, 0, 5, 180000L, j16), 180000L, "MicroMsg.AccInfo");
            return;
        }
        synchronized (this) {
            if (((ConcurrentHashMap) this.f67787v).containsKey(Integer.valueOf(i16))) {
                this.f67788w--;
                ((ConcurrentHashMap) this.f67787v).remove(Integer.valueOf(i16));
                if (this.f67788w == 0) {
                    e();
                }
            }
        }
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public byte[] Q0(String str) {
        xb xbVar;
        nh5 nh5Var;
        if (str != null && str.length() != 0) {
            Iterator it = this.f67786u.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    xbVar = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (str.equals(((pn3) entry.getKey()).f407529e)) {
                    xbVar = ((AxAuthData) entry.getValue()).f67800d;
                    break;
                }
            }
            if (xbVar != null && (nh5Var = xbVar.f414177d) != null && nh5Var.f405658d > 0) {
                try {
                    return nh5Var.f405660f.f181696a;
                } catch (Exception e16) {
                    boolean z16 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfo", "AccInfoCacheInWorker parseBuf exception:%s", c4.c(e16));
                }
            }
        }
        return null;
    }

    public String R() throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f67773e);
            sb6.append(x8.j(this.f67774f));
            sb6.append(x8.j(this.f67775g));
            sb6.append(x8.j(this.f67776h));
            sb6.append(x8.j(this.f67778m));
            sb6.append(this.f67779n);
            sb6.append(x8.j(this.f67781p));
            sb6.append(this.f67782q);
            sb6.append(this.C);
            sb6.append(this.f67783r);
            sb6.append(this.A.f67905a);
            sb6.append(this.A.f67906b);
            LinkedList<Map.Entry> linkedList = new LinkedList(this.f67784s.entrySet());
            Collections.sort(linkedList, new b(this));
            for (Map.Entry entry : linkedList) {
                sb6.append((String) entry.getKey());
                sb6.append(x8.j((byte[]) entry.getValue()));
            }
            LinkedList<Map.Entry> linkedList2 = new LinkedList(this.f67785t.entrySet());
            Collections.sort(linkedList2, new c(this));
            for (Map.Entry entry2 : linkedList2) {
                sb6.append(((Integer) entry2.getKey()).intValue());
                sb6.append(x8.j(((sn3) entry2.getValue()).toByteArray()));
            }
            LinkedList<Map.Entry> linkedList3 = new LinkedList(this.f67786u.entrySet());
            Collections.sort(linkedList3, new AccInfo$$b());
            for (Map.Entry entry3 : linkedList3) {
                sb6.append(x8.j(((pn3) entry3.getKey()).toByteArray()));
                sb6.append(x8.j(((AxAuthData) entry3.getValue()).f67800d.toByteArray()));
                sb6.append(x8.j(((AxAuthData) entry3.getValue()).f67801e));
            }
            Iterator it = this.f67789x.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
            }
            LinkedList<Map.Entry> linkedList4 = new LinkedList(this.f67790y.entrySet());
            Collections.sort(linkedList4, new d(this));
            for (Map.Entry entry4 : linkedList4) {
                sb6.append((String) entry4.getKey());
                sb6.append(((Integer) entry4.getValue()).intValue());
            }
            LinkedList<Map.Entry> linkedList5 = new LinkedList(this.f67791z.entrySet());
            Collections.sort(linkedList4, new e(this));
            for (Map.Entry entry5 : linkedList5) {
                sb6.append((String) entry5.getKey());
                sb6.append(((Integer) entry5.getValue()).intValue());
            }
            return x8.j(messageDigest.digest(sb6.toString().getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AccInfo", e16, "", new Object[0]);
            return "";
        }
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public byte[] V(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        for (Map.Entry entry : this.f67786u.entrySet()) {
            if (str.equals(((pn3) entry.getKey()).f407529e)) {
                return ((AxAuthData) entry.getValue()).f67801e;
            }
        }
        return null;
    }

    public void V0(int i16, byte[] bArr, byte[] bArr2, long j16) {
        LinkedList linkedList;
        byte[] bArr3;
        byte[] bArr4;
        long j17 = this.f67777i;
        if (j16 != j17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AccInfo", "timestamp mismatch, need:%s, income:%s", Long.valueOf(j17), Long.valueOf(j16));
            return;
        }
        sn3 sn3Var = (sn3) this.f67785t.get(Integer.valueOf(i16));
        if (sn3Var != null) {
            LinkedList linkedList2 = sn3Var.f410043e;
            if (linkedList2.size() != 0) {
                xb xbVar = new xb();
                try {
                    xbVar.parseFrom(bArr);
                    AxAuthData axAuthData = new AxAuthData();
                    axAuthData.f67800d = xbVar;
                    axAuthData.f67801e = bArr2;
                    nh5 nh5Var = xbVar.f414177d;
                    String strG1 = (nh5Var == null || nh5Var.f405658d <= 0 || (bArr4 = nh5Var.f405660f.f181696a) == null) ? "" : x8.G1(x8.j(bArr4));
                    nh5 nh5Var2 = xbVar.f414178e;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "setAxAuthSessionKey bussType[%s] ClientSessionKey[%s], ServerSessionKey:[%s], cookies[%s] timestamp[%s]", Integer.valueOf(i16), strG1, (nh5Var2 == null || nh5Var2.f405658d <= 0 || (bArr3 = nh5Var2.f405660f.f181696a) == null) ? "" : x8.G1(x8.j(bArr3)), x8.G1(x8.j(bArr2)), Long.valueOf(j16));
                    Iterator it = linkedList2.iterator();
                    while (it.hasNext()) {
                        pn3 pn3Var = (pn3) it.next();
                        Iterator it5 = this.f67786u.entrySet().iterator();
                        while (it5.hasNext()) {
                            Map.Entry entry = (Map.Entry) it5.next();
                            if (((pn3) entry.getKey()).f407528d != null && ((pn3) entry.getKey()).f407529e != null && ((pn3) entry.getKey()).f407528d.equals(pn3Var.f407528d) && ((pn3) entry.getKey()).f407529e.equals(pn3Var.f407529e)) {
                                it5.remove();
                            }
                        }
                        this.f67786u.put(pn3Var, axAuthData);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "receive axauth host " + pn3Var.f407529e, null);
                    }
                    rn3 rn3Var = xbVar.f414179f;
                    if (rn3Var == null || rn3Var.f409180d <= 0 || (linkedList = rn3Var.f409181e) == null || linkedList.size() <= 0) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "sm4gcm hostalgo size %d", Integer.valueOf(xbVar.f414179f.f409180d));
                    this.f67791z.clear();
                    Iterator it6 = xbVar.f414179f.f409181e.iterator();
                    while (it6.hasNext()) {
                        qn3 qn3Var = (qn3) it6.next();
                        this.f67791z.put(qn3Var.f408407d, Integer.valueOf(qn3Var.f408408e));
                        ql3.f.INSTANCE.c(26782, Integer.valueOf(qn3Var.f408408e), qn3Var.f408407d, 1, 0, "");
                    }
                    return;
                } catch (Exception e16) {
                    boolean z16 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfo", "AccInfoCacheInWorker parseBuf exception:%s", c4.c(e16));
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AccInfo", "can not get host list , buss type " + i16, null);
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public void Z() {
        this.f67786u.clear();
        this.f67791z.clear();
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public void Z0(String str, byte[] bArr) {
        this.f67784s.put(str, bArr);
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public void a(int i16) {
        Integer numValueOf = Integer.valueOf(this.f67779n);
        Integer numValueOf2 = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "summerauth setuin [%d -> %d], stack[%s]", numValueOf, numValueOf2, new c4());
        this.f67779n = i16;
    }

    public void c(int i16, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "addAxAuthHostList", null);
        sn3 sn3Var = new sn3();
        try {
            sn3Var.parseFrom(bArr);
            this.f67785t.put(Integer.valueOf(i16), sn3Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "add host " + i16 + " host " + ((pn3) sn3Var.f410043e.get(0)).f407528d, null);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfo", "exception:%s", c4.c(e16));
        }
    }

    public void d(String str, int i16) {
        this.f67790y.put(str, Integer.valueOf(i16));
        ql3.f.INSTANCE.c(26782, Integer.valueOf(i16), str, 2, 0, "");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e() {
        if (!qy1.d.g().l("clicfg_reuse_session", true, true, true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "clicfg_reuse_session false", null);
        } else {
            if (!isLogin()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfo", "ready to backup, but not login", null);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.network.AccInfo$$c
                @Override // java.lang.Runnable
                public final void run() {
                    Parcelable.Creator<AccInfo> creator = AccInfo.CREATOR;
                    AccInfo accInfo = this.f67793d;
                    accInfo.B = accInfo.R();
                    try {
                        u2.c().f67869v.h8(accInfo);
                    } catch (RemoteException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AccInfo", e16, "", new Object[0]);
                    } catch (NullPointerException e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AccInfo", e17, "", new Object[0]);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "backup accInfo hash:%s", accInfo.B);
                }
            }, "MicroMsg.AccInfo");
        }
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public int getUin() {
        return this.f67779n;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public String getUsername() {
        return this.f67773e;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public boolean isForeground() {
        return this.f67782q;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public boolean isLogin() {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        return this.C && (bArr = this.f67774f) != null && (bArr2 = this.f67775g) != null && (bArr3 = this.f67776h) != null && bArr.length > 0 && bArr2.length > 0 && bArr3.length > 0;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public byte[] n() {
        return this.f67778m;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public void n0(AccInfo accInfo) {
        if (accInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "recoveryAccInfo ignore. empty accinfo.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "recoveryAccInfo CgiKeyLength:[%d,%d]", Integer.valueOf(accInfo.A.f67905a.length()), Integer.valueOf(accInfo.A.f67906b.length()));
        this.f67773e = accInfo.f67773e;
        this.f67774f = accInfo.f67774f;
        this.f67775g = accInfo.f67775g;
        this.f67776h = accInfo.f67776h;
        this.f67778m = accInfo.f67778m;
        this.f67779n = accInfo.f67779n;
        this.f67781p = accInfo.f67781p;
        this.f67782q = accInfo.f67782q;
        this.C = accInfo.C;
        this.f67783r = accInfo.f67783r;
        this.f67784s = accInfo.f67784s;
        this.f67785t = accInfo.f67785t;
        this.f67786u = accInfo.f67786u;
        this.f67789x = accInfo.f67789x;
        this.f67790y = accInfo.f67790y;
        this.f67791z = accInfo.f67791z;
        this.A = accInfo.A;
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.network.AccInfo$$a
            @Override // java.lang.Runnable
            public final void run() {
                Parcelable.Creator<AccInfo> creator = AccInfo.CREATOR;
                AccInfo accInfo2 = this.f67792d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "recovery, calHash:%s, hash:%s", accInfo2.R(), accInfo2.B);
            }
        }, "MicroMsg.AccInfo");
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public String o() {
        return this.f67783r;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public byte[] p(int i16) {
        if (i16 == 1) {
            return this.f67774f;
        }
        if (i16 == 2) {
            return this.f67775g;
        }
        if (i16 != 3) {
            return null;
        }
        return this.f67776h;
    }

    public void p1(byte[] bArr) {
        String strL = bArr == null ? "" : x8.l(bArr);
        this.f67778m = bArr;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "oreh setCookie %s", strL);
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public byte[] q() {
        return this.f67781p;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public void reset() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "reset accinfo", null);
        this.f67773e = "";
        this.f67774f = null;
        this.f67778m = x8.h(r8.a().getString("server_id", ""));
        this.f67779n = 0;
        this.C = false;
        this.f67775g = null;
        this.f67776h = null;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public byte[] s(String str) {
        return (byte[]) this.f67784s.get(str);
    }

    @Override // com.tencent.mm.network.r
    public void setUsername(String str) {
        this.f67773e = str;
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public boolean t(String str) {
        LinkedList linkedList;
        if (str != null && str.length() != 0) {
            Iterator it = this.f67785t.entrySet().iterator();
            while (it.hasNext()) {
                sn3 sn3Var = (sn3) ((Map.Entry) it.next()).getValue();
                if (sn3Var != null && (linkedList = sn3Var.f410043e) != null) {
                    Iterator it5 = linkedList.iterator();
                    while (it5.hasNext()) {
                        pn3 pn3Var = (pn3) it5.next();
                        if (pn3Var != null && str.equals(pn3Var.f407529e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public String toString() {
        return (((((((("AccInfo:\n|-uin     =" + this.f67779n + "\n") + "|-user    =" + this.f67773e + "\n") + "|-wxuser  =" + this.f67783r + "\n") + "|-wxuser  =" + this.f67783r + "\n") + "|-singlesession =" + x8.j(p(1)) + "\n") + "|-clientsession =" + x8.j(p(2)) + "\n") + "|-serversession =" + x8.j(p(3)) + "\n") + "|-ecdhkey =" + x8.j(this.f67781p) + "\n") + "`-cookie  =" + x8.j(this.f67778m);
    }

    public void v0() {
        this.C = false;
        if (this.f67775g == null && this.f67776h == null && this.f67786u.isEmpty()) {
            return;
        }
        this.f67775g = null;
        this.f67776h = null;
        this.f67786u.clear();
        this.f67790y.clear();
        this.f67791z.clear();
        this.f67787v.clear();
    }

    public boolean w0(String str) {
        boolean zIsEmpty;
        if ("axhost".equals(str)) {
            return this.f67785t.isEmpty();
        }
        synchronized (this.f67789x) {
            zIsEmpty = this.f67789x.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f67773e);
        parcel.writeByteArray(this.f67774f);
        parcel.writeByteArray(this.f67775g);
        parcel.writeByteArray(this.f67776h);
        parcel.writeByteArray(this.f67778m);
        parcel.writeInt(this.f67779n);
        parcel.writeByteArray(this.f67781p);
        parcel.writeByte(this.f67782q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.C ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f67783r);
        parcel.writeInt(this.f67784s.size());
        for (Map.Entry entry : this.f67784s.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeByteArray((byte[]) entry.getValue());
        }
        try {
            parcel.writeInt(this.f67785t.size());
            for (Map.Entry entry2 : this.f67785t.entrySet()) {
                parcel.writeInt(((Integer) entry2.getKey()).intValue());
                parcel.writeByteArray(((sn3) entry2.getValue()).toByteArray());
            }
            parcel.writeInt(this.f67786u.size());
            for (Map.Entry entry3 : this.f67786u.entrySet()) {
                parcel.writeByteArray(((pn3) entry3.getKey()).toByteArray());
                parcel.writeParcelable((Parcelable) entry3.getValue(), i16);
            }
            parcel.writeStringList(this.f67789x);
            parcel.writeInt(this.f67790y.size());
            for (Map.Entry entry4 : this.f67790y.entrySet()) {
                parcel.writeString((String) entry4.getKey());
                parcel.writeInt(((Integer) entry4.getValue()).intValue());
            }
            parcel.writeInt(this.f67791z.size());
            for (Map.Entry entry5 : this.f67791z.entrySet()) {
                parcel.writeString((String) entry5.getKey());
                parcel.writeInt(((Integer) entry5.getValue()).intValue());
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AccInfo", e16, "", new Object[0]);
        }
        parcel.writeString(this.A.f67906b);
        parcel.writeString(this.A.f67905a);
        parcel.writeString(this.B);
        parcel.writeLong(this.f67777i);
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public void x0(boolean z16) {
        this.f67782q = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "somr accinfo setForeground :%b", Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public void z(byte[] bArr, byte[] bArr2, byte[] bArr3, int i16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "summerauth update session info: session single[%s] cli[%s], svr[%s] uin:%d -> %d timestamp:%s stack:[%s]", x8.G1(x8.j(bArr)), x8.G1(x8.j(bArr2)), x8.G1(x8.j(bArr3)), Integer.valueOf(this.f67779n), Integer.valueOf(i16), Long.valueOf(j16), new c4());
        if (bArr == null || bArr2 == null || bArr3 == null || bArr.length == 0 || bArr2.length == 0 || bArr3.length == 0) {
            this.C = false;
        }
        this.f67777i = j16;
        this.f67774f = bArr;
        this.f67775g = bArr2;
        this.f67776h = bArr3;
        this.f67779n = i16;
        this.f67787v.clear();
        f fVar = this.f67780o;
        if (fVar != null) {
            isLogin();
            fVar.getClass();
        }
    }

    @Override // com.tencent.mm.network.r, com.tencent.mm.network.o
    public byte[] z0(String str) {
        xb xbVar;
        nh5 nh5Var;
        if (str != null && str.length() != 0) {
            Iterator it = this.f67786u.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    xbVar = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (str.equals(((pn3) entry.getKey()).f407529e)) {
                    xbVar = ((AxAuthData) entry.getValue()).f67800d;
                    break;
                }
            }
            if (xbVar != null && (nh5Var = xbVar.f414178e) != null && nh5Var.f405658d > 0) {
                try {
                    return nh5Var.f405660f.f181696a;
                } catch (Exception e16) {
                    boolean z16 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfo", "AccInfoCacheInWorker parseBuf exception:%s", c4.c(e16));
                }
            }
        }
        return null;
    }

    public AccInfo(f fVar) {
        this.f67780o = null;
        this.f67782q = false;
        this.f67784s = new ConcurrentHashMap();
        this.f67785t = new ConcurrentHashMap();
        this.f67786u = new ConcurrentHashMap();
        this.f67787v = new ConcurrentHashMap();
        this.f67788w = -1;
        this.f67789x = new ArrayList();
        this.f67790y = new ConcurrentHashMap();
        this.f67791z = new ConcurrentHashMap();
        this.A = new i();
        this.C = false;
        this.f67780o = fVar;
        this.f67778m = x8.h(r8.a().getString("server_id", ""));
    }
}
