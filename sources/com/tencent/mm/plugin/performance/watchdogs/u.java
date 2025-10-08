package com.tencent.mm.plugin.performance.watchdogs;

import android.os.CancellationSignal;
import android.util.Log;
import com.tencent.matrix.resource.MemoryUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.q2;
import com.tencent.mm.vfs.r5;
import com.tencent.mm.vfs.r6;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* loaded from: classes9.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f144329d;

    public u(long j16) {
        this.f144329d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r6 r6VarJ;
        r6 r6Var;
        q2 q2VarB = ((r5) a3.f199467a.a()).b("hprofs");
        if (q2VarB != null) {
            q2VarB.r(new CancellationSignal());
        }
        String str = ((SimpleDateFormat) ((oh5.n) w.f144344g).getValue()).format(Calendar.getInstance().getTime());
        try {
            r6VarJ = r6.j(ei.k.f221376e.f("MLP", false));
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.MemoryLimitPublisher", th6, "", new Object[0]);
            r6VarJ = null;
        }
        if (r6VarJ != null) {
            if (r6VarJ.m()) {
                m2.s("MicroMsg.MemoryLimitPublisher", "HPROF file exists, delete and recreate: %s", r6VarJ.o());
                r6VarJ.l();
            }
            r6Var = r6VarJ;
        } else {
            r6Var = null;
        }
        if (r6Var == null) {
            m2.e("MicroMsg.MemoryLimitPublisher", "prepare hprof file failed, see log above", null);
            return;
        }
        m2.j("MicroMsg.MemoryLimitPublisher", "start fork dump heap: %s", r6Var.o());
        byte[] bArr = com.tencent.mm.plugin.expansions.i0.f94206a;
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            String strT = r6Var.t();
            kotlin.jvm.internal.o.f(strT, "getPath(...)");
            if (MemoryUtil.h(strT, 600L)) {
                m2.j("MicroMsg.MemoryLimitPublisher", "dump heap success", null);
                w wVar = w.f144338a;
                String strO = r6Var.o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                s sVar = s.f144315e;
                long j16 = this.f144329d;
                kotlin.jvm.internal.o.d(str);
                w.c(wVar, strO, sVar, j16, str);
                if (w.f144339b) {
                    m2.j("MicroMsg.MemoryLimitPublisher", "copy to external cache", null);
                    je3.d.b(new r6(r6Var.o()));
                } else {
                    int iHashCode = r6Var.hashCode();
                    long j17 = this.f144329d;
                    String strO2 = r6Var.o();
                    kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
                    w.b(wVar, iHashCode, j17, strO2);
                }
            } else {
                m2.e("MicroMsg.MemoryLimitPublisher", "dump heap failed", null);
                w wVar2 = w.f144338a;
                s sVar2 = s.f144316f;
                long j18 = this.f144329d;
                kotlin.jvm.internal.o.d(str);
                w.c(wVar2, "[dump failed]", sVar2, j18, str);
            }
            w.f144340c.set(false);
        } catch (Exception e16) {
            m2.n("MicroMsg.MemoryLimitPublisher", e16, "dump heap failed with exception", new Object[0]);
            w wVar3 = w.f144338a;
            String stackTraceString = Log.getStackTraceString(e16);
            kotlin.jvm.internal.o.f(stackTraceString, "getStackTraceString(...)");
            String strR = wk5.i0.r(wk5.i0.s(stackTraceString, '\n', ';', false, 4, null), "\t", "", false);
            s sVar3 = s.f144317g;
            long j19 = this.f144329d;
            kotlin.jvm.internal.o.d(str);
            w.c(wVar3, strR, sVar3, j19, str);
            w.f144340c.set(false);
        }
    }
}
