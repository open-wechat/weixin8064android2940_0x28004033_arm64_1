package io4;

import android.media.AudioManager;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.f;
import ho4.i0;
import ho4.j0;
import ho4.k0;
import iw1.d0;
import iw1.e0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes13.dex */
public final class d implements k0 {

    /* renamed from: i */
    public static e f271777i;

    /* renamed from: d */
    public static final d f271772d = new d();

    /* renamed from: e */
    public static final AtomicLong f271773e = new AtomicLong();

    /* renamed from: f */
    public static final g f271774f = h.a(a.f271768d);

    /* renamed from: g */
    public static final ho4.e f271775g = new ho4.e(false, null);

    /* renamed from: h */
    public static final ConcurrentHashMap f271776h = new ConcurrentHashMap();

    /* renamed from: m */
    public static final boolean f271778m = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_audio_ignore_lock_focus, false);

    /* renamed from: n */
    public static final boolean f271779n = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_audio_old_callback_logic, false);

    /* renamed from: o */
    public static final boolean f271780o = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_audio_block_duck, false);

    /* renamed from: p */
    public static final boolean f271781p = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_audio_use_system_request_result, false);

    public final void b(i0 i0Var) {
        e eVar = f271777i;
        if (eVar != null) {
            if (o.b(i0Var, eVar != null ? eVar.f271783b : null)) {
                m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "muteModeLastsession set null", null);
                f271777i = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ho4.j0 f(ho4.i0 r21, ho4.f r22) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io4.d.f(ho4.i0, ho4.f):ho4.j0");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0068 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #0 {, blocks: (B:30:0x0007, B:32:0x0037, B:34:0x003b, B:36:0x0042, B:44:0x0056, B:45:0x0068), top: B:51:0x0007 }] */
    @Override // ho4.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized ho4.j0 ig(ho4.i0 r6, ho4.f r7) {
        /*
            r5 = this;
            java.lang.String r0 = "requestFocus: already has focus "
            java.lang.String r1 = "requestFocus: "
            monitor-enter(r5)
            java.lang.String r2 = "requestScene"
            kotlin.jvm.internal.o.g(r6, r2)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r2 = "MicroMsg.AFS.AudioFocusManagerImpl"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6e
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L6e
            r3.append(r6)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r1 = ", "
            r3.append(r1)     // Catch: java.lang.Throwable -> L6e
            r3.append(r7)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r1 = ", "
            r3.append(r1)     // Catch: java.lang.Throwable -> L6e
            ho4.e r1 = io4.d.f271775g     // Catch: java.lang.Throwable -> L6e
            ho4.j0 r4 = r1.f263792b     // Catch: java.lang.Throwable -> L6e
            r3.append(r4)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L6e
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r4)     // Catch: java.lang.Throwable -> L6e
            ho4.j0 r2 = r1.f263792b     // Catch: java.lang.Throwable -> L6e
            if (r2 == 0) goto L68
            boolean r1 = r1.f263791a     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto L4f
            r1 = r2
            io4.e r1 = (io4.e) r1     // Catch: java.lang.Throwable -> L6e
            boolean r1 = r1.f271784c     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto L4f
            r1 = r2
            io4.e r1 = (io4.e) r1     // Catch: java.lang.Throwable -> L6e
            ho4.i0 r1 = r1.f271783b     // Catch: java.lang.Throwable -> L6e
            boolean r1 = kotlin.jvm.internal.o.b(r1, r6)     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto L4f
            r1 = 1
            goto L50
        L4f:
            r1 = 0
        L50:
            if (r1 == 0) goto L53
            goto L54
        L53:
            r2 = r4
        L54:
            if (r2 == 0) goto L68
            java.lang.String r6 = "MicroMsg.AFS.AudioFocusManagerImpl"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6e
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L6e
            r7.append(r2)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L6e
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r4)     // Catch: java.lang.Throwable -> L6e
            goto L6c
        L68:
            ho4.j0 r2 = r5.f(r6, r7)     // Catch: java.lang.Throwable -> L6e
        L6c:
            monitor-exit(r5)
            return r2
        L6e:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io4.d.ig(ho4.i0, ho4.f):ho4.j0");
    }

    public final void l(e eVar, boolean z16, boolean z17) {
        ho4.e eVar2 = f271775g;
        if (!o.b(eVar2.f263792b, eVar) && !z17) {
            m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "updateFocusState: not current focus session, no need to update", null);
            return;
        }
        if (z17) {
            m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "updateFocusState: force update, current focus state " + eVar2, null);
        }
        c cVar = new c(z16, eVar);
        eVar2.getClass();
        synchronized (eVar2) {
            cVar.invoke(eVar2);
        }
        m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "updateFocusState: " + eVar2, null);
    }

    @Override // ho4.k0
    public synchronized boolean nh(j0 session) {
        boolean z16;
        f fVar;
        o.g(session, "session");
        z16 = v4.h.a((AudioManager) ((n) f271774f).getValue(), ((e) session).f271786e) == 1;
        f271776h.remove(((e) session).f271783b);
        l((e) session, false, false);
        boolean zA = go4.a.a(((e) session).f271783b);
        Object[] objArr = new Object[3];
        e eVar = f271777i;
        objArr[0] = eVar;
        objArr[1] = Boolean.valueOf(eVar != null);
        objArr[2] = Boolean.valueOf(zA);
        m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "abandonFocus muteModeLastsession:%s, null:%s,  forbidFocus:%s", objArr);
        e eVar2 = f271777i;
        if (eVar2 != null && zA && eVar2.f271787f != null) {
            m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onResume!!", null);
            e eVar3 = f271777i;
            if (eVar3 != null && (fVar = eVar3.f271787f) != null) {
                fVar.onResume();
            }
        }
        m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "abandonFocus : " + session + " ,success:" + z16 + ", currentFocusState.focusSession:" + f271775g.f263792b, null);
        b(((e) session).f271783b);
        return z16;
    }

    @Override // ho4.k0
    public ho4.e uc() {
        return f271775g;
    }
}
