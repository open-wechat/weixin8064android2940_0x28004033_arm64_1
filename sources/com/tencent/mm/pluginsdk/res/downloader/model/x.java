package com.tencent.mm.pluginsdk.res.downloader.model;

import android.os.StatFs;
import com.tencent.mm.plugin.appbrand.appcache.j8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class x extends m implements i {

    /* renamed from: h */
    public static final ThreadLocal f179434h = new w();

    /* renamed from: e */
    public final int f179435e;

    /* renamed from: f */
    public final AtomicInteger f179436f;

    /* renamed from: g */
    public volatile g f179437g;

    public x(u uVar) {
        super(uVar);
        int i16 = uVar.f179423k;
        this.f179435e = i16;
        this.f179436f = new AtomicInteger(i16);
    }

    public String a() {
        return ((u) c()).f179418f;
    }

    public boolean b(long j16) {
        this.f179437g.c(f(), j16);
        r6 r6VarR = new r6(e()).r();
        if (r6VarR == null) {
            return true;
        }
        StatFs statFs = new StatFs(w6.i(r6VarR.o(), false));
        long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        m2.j("MicroMsg.ResDownloader.NetworkWorker", "ensureDiskSpace(%s): available.size:%d, expected.size:%d", f(), Long.valueOf(availableBlocksLong), Long.valueOf(j16));
        return availableBlocksLong < 0 || availableBlocksLong > j16;
    }

    public boolean d() {
        return this instanceof j8;
    }

    public String e() {
        return ((u) c()).b();
    }

    public String f() {
        return ((u) c()).f179413a;
    }

    public v g(t tVar) {
        if (!(!(this instanceof j8))) {
            return tVar.i(this);
        }
        rw.s sVar = (rw.s) bv4.n0.c(rw.s.class);
        String strF = f();
        ((qw.o) sVar).getClass();
        l0 l0Var = j0.f179380a;
        n0 n0VarE = l0Var.e(strF);
        if (n0VarE != null) {
            n0VarE.field_status = 1;
            l0Var.g(n0VarE, true);
        }
        return tVar.i(this);
    }

    public boolean retry() {
        boolean z16 = this.f179436f.decrementAndGet() > 0;
        this.f179437g.a(f(), this.f179435e, this.f179436f.get());
        return z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVarG = g((t) f179434h.get());
        if (vVarG != null) {
            this.f179437g.b(this, vVarG);
        } else {
            m2.e("MicroMsg.ResDownloader.NetworkWorker", "groupId = %s, performer get null response", getGroupId());
        }
    }
}
