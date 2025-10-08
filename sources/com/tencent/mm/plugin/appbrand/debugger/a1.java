package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.xq6;

/* loaded from: classes8.dex */
public class a1 {

    /* renamed from: a */
    public com.tencent.luggage.sdk.jsapi.component.service.x f73174a;

    /* renamed from: b */
    public final xq6 f73175b;

    /* renamed from: c */
    public String f73176c;

    /* renamed from: g */
    public b1 f73180g;

    /* renamed from: k */
    public long f73184k;

    /* renamed from: n */
    public boolean f73187n;

    /* renamed from: o */
    public boolean f73188o;

    /* renamed from: p */
    public final LinkedList f73189p;

    /* renamed from: q */
    public final LinkedList f73190q;

    /* renamed from: r */
    public final Map f73191r;

    /* renamed from: s */
    public final LinkedList f73192s;

    /* renamed from: t */
    public final HashMap f73193t;

    /* renamed from: u */
    public final Object f73194u;

    /* renamed from: v */
    public int f73195v;

    /* renamed from: w */
    public long f73196w;

    /* renamed from: x */
    public String f73197x;

    /* renamed from: y */
    public boolean f73198y;

    /* renamed from: d */
    public int f73177d = 0;

    /* renamed from: e */
    public int f73178e = 0;

    /* renamed from: f */
    public int f73179f = 0;

    /* renamed from: h */
    public final AtomicInteger f73181h = new AtomicInteger(0);

    /* renamed from: i */
    public long f73182i = 0;

    /* renamed from: j */
    public long f73183j = 0;

    /* renamed from: l */
    public long f73185l = System.currentTimeMillis();

    /* renamed from: m */
    public final AtomicInteger f73186m = new AtomicInteger(0);

    public a1() {
        new HashMap();
        new HashMap();
        this.f73189p = new LinkedList();
        this.f73190q = new LinkedList();
        this.f73191r = new HashMap();
        this.f73192s = new LinkedList();
        this.f73193t = new HashMap();
        this.f73194u = new Object();
        this.f73195v = 0;
        this.f73196w = 0L;
        this.f73198y = false;
        xq6 xq6Var = new xq6();
        this.f73175b = xq6Var;
        xq6Var.f414577d = com.tencent.mm.sdk.platformtools.z.f182623h;
    }

    public synchronized int a() {
        return this.f73177d;
    }

    public void b(com.tencent.luggage.sdk.jsapi.component.service.x xVar, String str) {
        this.f73174a = xVar;
        y1.f73422a = xVar.getRuntime().a0().f28811x0;
        this.f73180g = y1.f(str);
        AppBrandSysConfigLU appBrandSysConfigLUI0 = this.f73174a.getRuntime().i0();
        if (appBrandSysConfigLUI0 != null) {
            appBrandSysConfigLUI0.f28831y = this.f73180g.f73207e;
            appBrandSysConfigLUI0.f28832z = true;
            ia1.a aVar = (ia1.a) xVar.getRuntime().b(ia1.a.class);
            if (aVar != null) {
                aVar.f268695e = !appBrandSysConfigLUI0.f28831y;
            }
        }
    }

    public synchronized boolean c() {
        return this.f73187n;
    }

    public synchronized boolean d() {
        synchronized (this) {
        }
        return this.f73179f == 3;
        return this.f73179f == 3;
    }

    public synchronized void e(int i16) {
        this.f73179f = i16;
    }

    public void f() {
        this.f73184k = System.currentTimeMillis();
    }
}
