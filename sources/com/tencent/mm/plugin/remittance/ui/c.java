package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import java.util.Iterator;
import wq4.jj0;
import wq4.kj0;

/* loaded from: classes10.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f148330a;

    /* renamed from: b, reason: collision with root package name */
    public final kj0 f148331b;

    /* renamed from: c, reason: collision with root package name */
    public kj0 f148332c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f148333d;

    public c() {
        this.f148330a = null;
        this.f148331b = null;
        this.f148332c = null;
        this.f148333d = false;
    }

    public final int a() {
        Iterator it = b().f403179f.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((jj0) it.next()).f402430m == 0) {
                i16++;
            }
        }
        return i16;
    }

    public kj0 b() {
        kj0 kj0Var = this.f148332c;
        return kj0Var != null ? kj0Var : this.f148331b;
    }

    public long c() {
        long j16 = 0;
        if (this.f148331b == null) {
            return 0L;
        }
        Iterator it = b().f403179f.iterator();
        while (it.hasNext()) {
            jj0 jj0Var = (jj0) it.next();
            if (jj0Var.f402430m == 0 && jj0Var.f402432o) {
                j16 += jj0Var.f402427g;
            }
        }
        return j16;
    }

    public boolean d() {
        return b() != null && b().f403179f.size() > 0;
    }

    public c(Context context, kj0 kj0Var) {
        this.f148330a = null;
        this.f148331b = null;
        this.f148332c = null;
        this.f148333d = false;
        this.f148330a = context;
        this.f148331b = kj0Var;
        if (kj0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtraBuyInfoHelper", "no extra buy info", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtraBuyInfoHelper", "init. title = %s, detail count = %d", kj0Var.f403178e, Integer.valueOf(kj0Var.f403179f.size()));
        Iterator it = kj0Var.f403179f.iterator();
        while (it.hasNext()) {
            jj0 jj0Var = (jj0) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtraBuyInfoHelper", "extra buy item: %d, %s", Long.valueOf(jj0Var.f402424d), jj0Var.f402425e);
        }
    }
}
