package na0;

import android.os.Looper;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p2;
import com.tencent.thumbplayer.api.TPPlayerMgr;

/* loaded from: classes11.dex */
public final class w implements TPPlayerMgr.OnLogListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f309515a;

    public w(z zVar) {
        this.f309515a = zVar;
    }

    @Override // com.tencent.thumbplayer.api.TPPlayerMgr.OnLogListener
    public int d(String str, String str2) {
        z zVar = this.f309515a;
        if (!z.aa(zVar, zVar.f309519e)) {
            return 0;
        }
        p2 p2Var = zVar.f309518d;
        if (p2Var == null) {
            kotlin.jvm.internal.o.o("log");
            throw null;
        }
        String str3 = str + ':' + str2;
        if (m2.f182329b == null || p2Var.b() > 1) {
            return 0;
        }
        long j16 = p2Var.f182418a;
        if (j16 == 0) {
            return 0;
        }
        m2.f182329b.logD(j16, "Finder.TPPlayerMgr", "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str3 == null ? "" : str3);
        return 0;
    }

    @Override // com.tencent.thumbplayer.api.TPPlayerMgr.OnLogListener
    public int e(String str, String str2) {
        z zVar = this.f309515a;
        if (z.aa(zVar, zVar.f309519e)) {
            p2 p2Var = zVar.f309518d;
            if (p2Var == null) {
                kotlin.jvm.internal.o.o("log");
                throw null;
            }
            p2Var.a("Finder.TPPlayerMgr", str + ':' + str2, new Object[0]);
        } else {
            m2.e("Finder.TPPlayerMgr", str + ':' + str2, null);
        }
        return 0;
    }

    @Override // com.tencent.thumbplayer.api.TPPlayerMgr.OnLogListener
    public int i(String str, String str2) {
        z zVar = this.f309515a;
        if (z.aa(zVar, zVar.f309519e)) {
            p2 p2Var = zVar.f309518d;
            if (p2Var == null) {
                kotlin.jvm.internal.o.o("log");
                throw null;
            }
            p2Var.c("Finder.TPPlayerMgr", str + ':' + str2, new Object[0]);
        } else {
            m2.j("Finder.TPPlayerMgr", str + ':' + str2, null);
        }
        return 0;
    }

    @Override // com.tencent.thumbplayer.api.TPPlayerMgr.OnLogListener
    public int v(String str, String str2) {
        z zVar = this.f309515a;
        if (!z.aa(zVar, zVar.f309519e)) {
            return 0;
        }
        p2 p2Var = zVar.f309518d;
        if (p2Var == null) {
            kotlin.jvm.internal.o.o("log");
            throw null;
        }
        String str3 = str + ':' + str2;
        if (m2.f182329b == null || p2Var.b() > 0) {
            return 0;
        }
        long j16 = p2Var.f182418a;
        if (j16 == 0) {
            return 0;
        }
        m2.f182329b.logV(j16, "Finder.TPPlayerMgr", "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str3 == null ? "" : str3);
        return 0;
    }

    @Override // com.tencent.thumbplayer.api.TPPlayerMgr.OnLogListener
    public int w(String str, String str2) {
        z zVar = this.f309515a;
        if (!z.aa(zVar, zVar.f309519e)) {
            m2.s("Finder.TPPlayerMgr", str + ':' + str2, null);
            return 0;
        }
        p2 p2Var = zVar.f309518d;
        if (p2Var == null) {
            kotlin.jvm.internal.o.o("log");
            throw null;
        }
        String str3 = str + ':' + str2;
        if (m2.f182329b == null || p2Var.b() > 3) {
            return 0;
        }
        long j16 = p2Var.f182418a;
        if (j16 == 0) {
            return 0;
        }
        if (str3 == null) {
            str3 = "";
        }
        m2.f182329b.logW(j16, "Finder.TPPlayerMgr", "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str3);
        return 0;
    }
}
