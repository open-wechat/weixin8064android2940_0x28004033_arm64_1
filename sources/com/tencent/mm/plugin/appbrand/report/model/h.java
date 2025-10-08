package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.report.q2;
import com.tencent.mm.plugin.appbrand.report.r2;
import com.tencent.mm.plugin.appbrand.report.t2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h {

    /* renamed from: a */
    public final t2 f82887a;

    /* renamed from: b */
    public volatile String f82888b;

    /* renamed from: c */
    public volatile String f82889c;

    /* renamed from: d */
    public volatile AppBrandRuntime f82890d;

    /* renamed from: e */
    public volatile long f82891e = 0;

    /* renamed from: f */
    public volatile long f82892f = 0;

    /* renamed from: g */
    public final LinkedList f82893g = new LinkedList();

    public h(int i16) {
        this.f82887a = new t2("MicroMsg.AppBrandPageViewStatistics[" + i16 + "]");
    }

    public long a() {
        boolean z16 = false;
        if (!(1 == this.f82887a.f83312a.get())) {
            int i16 = this.f82887a.f83312a.get();
            if (!(-1 == i16 || 2 == i16)) {
                return 0L;
            }
        }
        long j16 = this.f82887a.f83316e;
        long j17 = this.f82891e;
        long j18 = this.f82892f;
        if (j16 <= 0) {
            if (b()) {
                return 0L;
            }
            if (this.f82890d != null && this.f82890d.R) {
                z16 = true;
            }
            m2.j("MicroMsg.AppBrandPageViewStatistics", "foregroundMs invalid(%d), loadStart %d, loadCost %d, [%s/%s], runtimeIsFinishing=%b", Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), this.f82889c, this.f82888b, Boolean.valueOf(z16));
            if (j17 > 0 && j18 > 0 && j16 == 0) {
                boolean z17 = x8.f182599a;
                return System.currentTimeMillis() - j17;
            }
        }
        return Math.max(0L, j16);
    }

    public boolean b() {
        return this.f82891e > 0 && this.f82892f <= 0;
    }

    public void c() {
        t2 t2Var = this.f82887a;
        boolean z16 = t2Var.f83312a.getAndSet(2) != 2;
        if (z16) {
            t2Var.f83313b.b();
            q2 q2Var = t2Var.f83315d;
            t2Var.f83313b = q2Var;
            q2Var.getClass();
            boolean z17 = x8.f182599a;
            q2Var.f83040a = System.currentTimeMillis();
        }
        if (!z16) {
            return;
        }
        while (true) {
            LinkedList linkedList = this.f82893g;
            if (linkedList.isEmpty()) {
                return;
            } else {
                ((Runnable) linkedList.pollFirst()).run();
            }
        }
    }

    public void d() {
        if (this.f82891e <= 0) {
            return;
        }
        t2 t2Var = this.f82887a;
        boolean z16 = t2Var.f83312a.getAndSet(1) != 1;
        if (z16) {
            t2Var.f83313b.b();
            r2 r2Var = t2Var.f83314c;
            t2Var.f83313b = r2Var;
            r2Var.getClass();
            boolean z17 = x8.f182599a;
            r2Var.f83303a = System.currentTimeMillis();
        }
        if (z16) {
            this.f82893g.clear();
        }
    }

    public void e(AppBrandRuntime appBrandRuntime) {
        this.f82889c = appBrandRuntime.f70470m;
        this.f82890d = appBrandRuntime;
    }
}
