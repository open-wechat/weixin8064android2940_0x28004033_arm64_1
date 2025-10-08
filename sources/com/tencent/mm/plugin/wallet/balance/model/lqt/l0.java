package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.util.Base64;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.locks.ReentrantLock;
import wq4.d34;
import wq4.ic;
import wq4.uk0;
import wq4.vm4;
import wq4.ys;

/* loaded from: classes10.dex */
public class l0 {

    /* renamed from: q */
    public static final l0 f167643q = new l0();

    /* renamed from: r */
    public static final String f167644r;

    /* renamed from: s */
    public static final String f167645s;

    /* renamed from: a */
    public d34 f167646a;

    /* renamed from: b */
    public d34 f167647b;

    /* renamed from: c */
    public long f167648c;

    /* renamed from: d */
    public long f167649d;

    /* renamed from: e */
    public List f167650e;

    /* renamed from: f */
    public List f167651f;

    /* renamed from: h */
    public String f167653h;

    /* renamed from: i */
    public String f167654i;

    /* renamed from: j */
    public String f167655j;

    /* renamed from: k */
    public int f167656k;

    /* renamed from: l */
    public String f167657l;

    /* renamed from: m */
    public String f167658m;

    /* renamed from: n */
    public uk0 f167659n;

    /* renamed from: o */
    public LinkedList f167660o;

    /* renamed from: g */
    public final ReentrantLock f167652g = new ReentrantLock();

    /* renamed from: p */
    public final Vector f167661p = new Vector();

    static {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.D() + "wallet/lqt/");
        sb6.append("/save/");
        f167644r = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(vj0.b.D() + "wallet/lqt/");
        sb7.append("/fetch/");
        f167645s = sb7.toString();
    }

    public final void a(boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        d34 d34Var = z16 ? this.f167646a : this.f167647b;
        long j16 = z16 ? this.f167648c : this.f167649d;
        if (d34Var != null || !z16) {
            if (jCurrentTimeMillis - j16 > 3600000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtBindQueryInfoCache", "checkCache, saveCache time exceed, try reload from disk", null);
                return;
            }
            return;
        }
        String str = z16 ? f167644r : f167645s;
        Iterable iterableT = w6.t(str, false);
        if (iterableT == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtBindQueryInfoCache", "tryLoadCacheFromDisk: %s, save: %s", iterableT, Boolean.valueOf(z16));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Iterator it = iterableT.iterator();
        while (it.hasNext()) {
            String str2 = ((com.tencent.mm.vfs.x1) it.next()).f199918b;
            String str3 = str + str2;
            long jU = x8.U(str2, 0L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtBindQueryInfoCache", "file name: %s", Long.valueOf(jU));
            if (jU <= 0) {
                w6.h(str3);
            } else if (jCurrentTimeMillis2 - jU < 3600000) {
                byte[] bArrO = w6.O(str3, 0, -1);
                d34 d34Var2 = new d34();
                try {
                    d34Var2.parseFrom(bArrO);
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LqtBindQueryInfoCache", e16, "parse bindquery from cache error: %s", e16.getMessage());
                    d34Var2 = null;
                }
                if (d34Var2 != null) {
                    ReentrantLock reentrantLock = this.f167652g;
                    reentrantLock.lock();
                    if (z16) {
                        this.f167646a = d34Var2;
                        this.f167650e = null;
                        this.f167648c = jU;
                    } else {
                        this.f167647b = d34Var2;
                        this.f167651f = null;
                        this.f167649d = jU;
                    }
                    reentrantLock.unlock();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtBindQueryInfoCache", "succ get saveCache: %s %s", d34Var2, Long.valueOf(jU));
                    return;
                }
            } else {
                w6.h(str3);
            }
        }
    }

    public Bankcard b(boolean z16) {
        List<Bankcard> listD;
        a(z16);
        d34 d34Var = z16 ? this.f167646a : this.f167647b;
        if (d34Var == null || x8.K0(d34Var.f397034d) || (listD = d(z16)) == null || listD.size() <= 0) {
            return null;
        }
        String str = d34Var.f397034d;
        if (x8.K0(str)) {
            return null;
        }
        for (Bankcard bankcard : listD) {
            if (bankcard != null && str.equals(bankcard.field_bindSerial)) {
                return bankcard;
            }
        }
        return null;
    }

    public List c(boolean z16) {
        a(z16);
        if ((z16 ? this.f167646a : this.f167647b) != null) {
            return d(z16);
        }
        return null;
    }

    public final List d(boolean z16) {
        Bankcard bankcardB;
        Bankcard bankcardB2;
        ReentrantLock reentrantLock = this.f167652g;
        d34 d34Var = z16 ? this.f167646a : this.f167647b;
        try {
            reentrantLock.lock();
            if (d34Var == null) {
                if (z16) {
                    this.f167650e = null;
                } else {
                    this.f167651f = null;
                }
                return null;
            }
            if (z16) {
                List list = this.f167650e;
                if (list != null && list.size() > 0) {
                    return this.f167650e;
                }
            } else {
                List list2 = this.f167651f;
                if (list2 != null && list2.size() > 0) {
                    return this.f167651f;
                }
            }
            if (z16) {
                this.f167650e = new ArrayList();
                ic icVar = this.f167646a.f397037g;
                if (icVar != null && (bankcardB2 = rf4.r1.b(icVar)) != null) {
                    this.f167650e.add(bankcardB2);
                }
                LinkedList linkedList = this.f167646a.f397035e;
                if (linkedList != null && linkedList.size() > 0) {
                    Iterator it = this.f167646a.f397035e.iterator();
                    while (it.hasNext()) {
                        Bankcard bankcardB3 = rf4.i.b((ys) it.next());
                        if (bankcardB3 != null) {
                            this.f167650e.add(bankcardB3);
                        }
                    }
                }
                return this.f167650e;
            }
            this.f167651f = new ArrayList();
            ic icVar2 = this.f167647b.f397037g;
            if (icVar2 != null && (bankcardB = rf4.r1.b(icVar2)) != null) {
                this.f167651f.add(bankcardB);
            }
            LinkedList linkedList2 = this.f167647b.f397035e;
            if (linkedList2 != null && linkedList2.size() > 0) {
                Iterator it5 = this.f167647b.f397035e.iterator();
                while (it5.hasNext()) {
                    Bankcard bankcardB4 = rf4.i.b((ys) it5.next());
                    if (bankcardB4 != null) {
                        this.f167651f.add(bankcardB4);
                    }
                }
            }
            return this.f167651f;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void e(d34 d34Var, boolean z16, boolean z17, String str) {
        if (z17) {
            x3.h(new h0(this, str));
            return;
        }
        if (d34Var != null) {
            ReentrantLock reentrantLock = this.f167652g;
            reentrantLock.lock();
            if (z16) {
                this.f167646a = d34Var;
                this.f167650e = null;
                this.f167648c = System.currentTimeMillis();
            } else {
                this.f167647b = d34Var;
                this.f167651f = null;
                this.f167649d = System.currentTimeMillis();
            }
            reentrantLock.unlock();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtBindQueryInfoCache", "setCache: %s, save: %s", d34Var, Boolean.valueOf(z16));
            try {
                ot4.d.b(new j0(this, d34Var.toByteArray(), z16), "LqtBindQueryInfoCache_saveCacheToDiski");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LqtBindQueryInfoCache", e16, "saveCacheToDisk error: %s", e16.getMessage());
            }
            x3.h(new i0(this));
        }
    }

    public void f(vm4 vm4Var, int i16) {
        this.f167653h = vm4Var.f412637g;
        this.f167654i = vm4Var.f412638h;
        this.f167655j = vm4Var.f412639i;
        this.f167656k = vm4Var.f412640m;
        this.f167657l = vm4Var.f412642o;
        this.f167659n = vm4Var.f412643p;
        this.f167660o = vm4Var.f412653z;
        vm4 vm4Var2 = new vm4();
        vm4Var2.BaseResponse = vm4Var.BaseResponse;
        vm4Var2.f412641n = vm4Var.f412641n;
        vm4Var2.f412645r = vm4Var.f412645r;
        vm4Var2.f412646s = vm4Var.f412646s;
        vm4Var2.f412647t = vm4Var.f412647t;
        vm4Var2.f412648u = vm4Var.f412648u;
        vm4Var2.f412649v = vm4Var.f412649v;
        vm4Var2.f412650w = vm4Var.f412650w;
        vm4Var2.f412651x = vm4Var.f412651x;
        vm4Var2.f412652y = vm4Var.f412652y;
        r4 r4VarH = r4.H("WCPay.OnClickPurchaseRes");
        String str = "";
        String str2 = ((String) rg0.j1.u().d().l(2, "")) + i16;
        try {
            byte[] byteArray = vm4Var2.toByteArray();
            String strEncodeToString = byteArray.length > 0 ? Base64.encodeToString(byteArray, 0) : "";
            if (strEncodeToString != null && strEncodeToString.length() != 0) {
                str = strEncodeToString;
            }
            r4VarH.putString(str2, str);
        } catch (Exception unused) {
        }
    }
}
