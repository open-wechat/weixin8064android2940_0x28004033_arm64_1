package sm3;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.rtos.service.RtosWatchServiceGuard;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import gl.d4;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import nt0.g9;
import r53.i3;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public final class l extends bv4.w implements mm3.e {

    /* renamed from: d */
    public SharedPreferences f357506d;

    /* renamed from: e */
    public String f357507e;

    /* renamed from: f */
    public String f357508f;

    /* renamed from: h */
    public int f357510h;

    /* renamed from: p */
    public boolean f357515p;

    /* renamed from: q */
    public boolean f357516q;

    /* renamed from: r */
    public int f357517r;

    /* renamed from: g */
    public qm3.b f357509g = new qm3.b();

    /* renamed from: i */
    public final ReentrantLock f357511i = new ReentrantLock();

    /* renamed from: m */
    public final Intent f357512m = new Intent(a3.f181960a, (Class<?>) RtosWatchServiceGuard.class);

    /* renamed from: n */
    public final ArrayList f357513n = new ArrayList();

    /* renamed from: o */
    public final rm3.n f357514o = new rm3.n();

    /* renamed from: s */
    public final e4 f357518s = new e4(new k(this), false);

    /* renamed from: t */
    public final e4 f357519t = new e4(new e(this), false);

    /* renamed from: u */
    public final z f357520u = new z(new h(this));

    /* renamed from: v */
    public final mm3.f f357521v = new i(this);

    public l() {
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "RtosServiceImpl init", null);
    }

    public void Ba(mm3.f fVar) {
        z zVar = this.f357520u;
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "startAndBindService", null);
        ReentrantLock reentrantLock = this.f357511i;
        reentrantLock.lock();
        try {
            if (!zVar.f357544e) {
                m2.j("MicroMsg.Rtos.RtosServiceImpl", "start service count = " + this.f357517r + " in 60s", null);
                if (this.f357517r == 0) {
                    this.f357518s.c(300000L, 300000L);
                }
                this.f357517r++;
                Context context = a3.f181960a;
                Intent intent = this.f357512m;
                context.startService(intent);
                a3.f181960a.bindService(intent, zVar, 1);
                if (fVar != null) {
                    this.f357513n.add(fVar);
                }
                this.f357519t.c(60000L, 60000L);
            } else if (fVar != null) {
                fVar.a();
            }
            qm3.b bVar = this.f357509g;
            if (bVar.f338137b == 0) {
                bVar.f338137b = System.currentTimeMillis();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Rtos.RtosServiceImpl", e16, "tryStartService fail.", new Object[0]);
        }
        reentrantLock.unlock();
    }

    public void Ca() {
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "tryStopService", null);
        this.f357519t.d();
        z zVar = this.f357520u;
        if (zVar.f357544e) {
            a3.f181960a.stopService(this.f357512m);
            if (this.f357516q) {
                this.f357516q = false;
                a3.f181960a.unbindService(zVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa() {
        /*
            Method dump skipped, instructions count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sm3.l.aa():void");
    }

    public void da() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "cleanRtosBindUserName", null);
        SharedPreferences sharedPreferences = this.f357506d;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorRemove = editorEdit.remove(d4.COL_USERNAME)) != null) {
            editorRemove.commit();
        }
        this.f357508f = null;
    }

    public void fa() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences.Editor editorRemove2;
        SharedPreferences.Editor editorRemove3;
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "clearRtosBindInfo", null);
        SharedPreferences sharedPreferences = this.f357506d;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorRemove = editorEdit.remove(TPDownloadProxyEnum.USER_MAC)) != null && (editorRemove2 = editorRemove.remove(d4.COL_USERNAME)) != null && (editorRemove3 = editorRemove2.remove("had_inserted_notification")) != null) {
            editorRemove3.commit();
        }
        this.f357507e = null;
        this.f357508f = null;
    }

    public final void ga() {
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "insertNotificationToWeixin", null);
        i8 i8Var = new i8();
        i8Var.p1(2);
        i8Var.h1(System.currentTimeMillis());
        i8Var.setType(1);
        i8Var.G1("weixin");
        i8Var.g1(a3.f181960a.getString(R.string.n30));
        g9.x(i8Var);
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p("weixin");
        if (p3VarP != null) {
            p3VarP.t1(a3.f181960a.getString(R.string.n30));
            p3VarP.b2(p3VarP.g1() + 1);
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, "weixin");
        } else {
            p3 p3Var = new p3();
            p3Var.t1(a3.f181960a.getString(R.string.n30));
            p3Var.e2("weixin");
            p3Var.b2(1);
            ((u1) ((i3) j1.s(i3.class))).ga().I(p3Var);
        }
    }

    public final void ma(int i16) {
        qm3.b bVar = this.f357509g;
        long jCurrentTimeMillis = System.currentTimeMillis();
        qm3.b bVar2 = this.f357509g;
        bVar.f338138c = jCurrentTimeMillis - bVar2.f338137b;
        bVar2.f338137b = 0L;
        bVar2.f338139d = i16;
        bVar2.f338136a = 61;
        sa(bVar2);
    }

    public void sa(qm3.b p16) {
        kotlin.jvm.internal.o.g(p16, "p");
        this.f357509g = p16;
        g0.INSTANCE.c(26126, Integer.valueOf(p16.f338136a), Long.valueOf(p16.f338138c), Integer.valueOf(p16.f338139d), Integer.valueOf(p16.f338140e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0066 A[PHI: r0
  0x0066: PHI (r0v7 android.database.Cursor) = (r0v6 android.database.Cursor), (r0v13 android.database.Cursor) binds: [B:67:0x0064, B:60:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ya() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sm3.l.ya():void");
    }
}
