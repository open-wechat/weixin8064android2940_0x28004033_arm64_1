package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class c0 {

    /* renamed from: b */
    public long f140717b;

    /* renamed from: c */
    public long f140718c;

    /* renamed from: d */
    public String f140719d;

    /* renamed from: e */
    public ArrayList f140720e;

    /* renamed from: f */
    public String f140721f;

    /* renamed from: g */
    public long f140722g;

    /* renamed from: h */
    public String f140723h;

    /* renamed from: l */
    public de5.c f140727l;

    /* renamed from: i */
    public final ArrayList f140724i = new ArrayList(10);

    /* renamed from: j */
    public ArrayList f140725j = new ArrayList(10);

    /* renamed from: k */
    public final ArrayList f140726k = new ArrayList(2);

    /* renamed from: m */
    public final de5.j f140728m = new a0(this);

    /* renamed from: a */
    public ArrayList f140716a = new ArrayList(10);

    public synchronized ArrayList a() {
        return (ArrayList) this.f140716a.clone();
    }

    public w b(String str) {
        ArrayList arrayList = this.f140716a;
        if (arrayList == null || str == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (wVar != null && wVar.f141041c.equals(str)) {
                return wVar;
            }
        }
        return null;
    }

    public x c(String str) {
        ArrayList arrayList = this.f140724i;
        if (arrayList == null || str == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (xVar != null && xVar.f141050a.equals(str)) {
                return xVar;
            }
        }
        return null;
    }

    public String d(int i16) {
        ArrayList arrayList = this.f140716a;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (wVar != null && i16 == wVar.f141039a) {
                return wVar.f141041c;
            }
        }
        return null;
    }

    public void e() {
        this.f140725j.clear();
        this.f140716a.clear();
        this.f140726k.clear();
        this.f140724i.clear();
        this.f140717b = 0L;
        this.f140718c = 0L;
        this.f140719d = null;
        this.f140720e = null;
        this.f140721f = null;
        synchronized (this.f140726k) {
            this.f140726k.clear();
        }
        de5.c cVar = this.f140727l;
        if (cVar != null) {
            cVar.cancel(false);
        }
    }

    public void f(String str, String str2, int i16) {
        ArrayList arrayList;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || (arrayList = this.f140724i) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (xVar != null && xVar.f141051b.equals(str)) {
                if (!xVar.f141050a.equals(str2) && xVar.f141052c <= i16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkMemberMgr", "add member cache, username:%s, openid old %s new %s", str, xVar.f141050a, str2);
                    xVar.f141050a = str2;
                }
                int i17 = xVar.f141052c;
                if (i17 < i16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkMemberMgr", "member cache, username:%s, reliable old %d new %d", str, Integer.valueOf(i17), Integer.valueOf(i16));
                    xVar.f141052c = i16;
                    return;
                }
                return;
            }
        }
        x xVar2 = new x();
        xVar2.f141051b = str;
        xVar2.f141050a = str2;
        xVar2.f141052c = i16;
        arrayList.add(xVar2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkMemberMgr", "add member cache, username:%s, openid %s, reliable %d", str, str2, Integer.valueOf(i16));
    }

    public void g(int i16, int i17) {
        ArrayList arrayList = this.f140716a;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (wVar != null && wVar.f141039a == i16) {
                wVar.f141044f = i17;
            }
        }
    }
}
