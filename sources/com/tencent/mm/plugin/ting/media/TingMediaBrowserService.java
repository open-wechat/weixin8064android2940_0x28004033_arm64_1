package com.tencent.mm.plugin.ting.media;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.q;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.d0;
import android.support.v4.media.session.p;
import android.support.v4.media.session.y;
import b94.e2;
import b94.k2;
import b94.z0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import eo.g0;
import f74.v4;
import gf5.fz;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kb0;
import gf5.pb0;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import o74.l;
import o74.r;
import oh5.g;
import oh5.h;
import oh5.n;
import pa0.i3;
import rd5.t0;
import rd5.u0;
import s01.f;
import s74.m0;
import u74.c;
import u74.e;
import u74.j;
import u74.k;
import u74.m;
import u74.z;
import vj.ja;
import vj.ka;
import vj.v8;
import vt.k0;
import wt.i0;
import y20.i;
import y74.d;
import z74.b1;
import z74.i1;
import z74.t;
import zs4.b;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\b\tB\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/ting/media/TingMediaBrowserService;", "Lcom/tencent/mm/plugin/ting/media/BaseTingMediaBrowserService;", "Lz74/t;", "Lz74/b1;", "Lb94/z0;", "Lu74/c;", "<init>", "()V", "u74/e", "u74/g", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingMediaBrowserService extends BaseTingMediaBrowserService implements t, b1, z0, c {
    public static final e C = new e(null);
    public final g A;
    public final g B;

    /* renamed from: n */
    public y f164696n;

    /* renamed from: o */
    public d0 f164697o;

    /* renamed from: p */
    public final z f164698p;

    /* renamed from: q */
    public long f164699q;

    /* renamed from: r */
    public int f164700r;

    /* renamed from: s */
    public kb0 f164701s;

    /* renamed from: t */
    public String f164702t;

    /* renamed from: u */
    public Bitmap f164703u;

    /* renamed from: v */
    public pb0 f164704v;

    /* renamed from: w */
    public String f164705w;

    /* renamed from: x */
    public String f164706x;

    /* renamed from: y */
    public q f164707y;

    /* renamed from: z */
    public final g f164708z;

    public TingMediaBrowserService() {
        ((f) ((i) n0.c(i.class))).aa();
        this.f164698p = new z();
        this.f164702t = "";
        this.f164705w = "";
        this.f164706x = "";
        this.f164707y = new q();
        this.f164708z = h.a(new k(this));
        this.A = h.a(new u74.i(this));
        this.B = h.a(new j(this));
    }

    @Override // z74.t
    public void A(a84.c cVar, ka currentState, ka oldState) {
        o.g(currentState, "currentState");
        o.g(oldState, "oldState");
    }

    public final void G0(int i16, kb0 kb0Var) throws Resources.NotFoundException {
        fz fzVarD;
        fz fzVarD2;
        if (Build.VERSION.SDK_INT == 26) {
            m2.j("MicroMsg.TingMediaBrowserService", "api 26 disable notify", null);
            return;
        }
        g gVar = this.f164708z;
        if (i16 != 0) {
            boolean z16 = true;
            if (i16 != 1) {
                String title = (kb0Var == null || (fzVarD2 = kb0Var.d()) == null) ? null : fzVarD2.getTitle();
                String strC = (kb0Var == null || (fzVarD = kb0Var.d()) == null) ? null : fzVarD.c();
                if (title == null || strC == null) {
                    m2.j("MicroMsg.TingMediaBrowserService", "updateSystemNotify but title(" + title + ") or desc(" + strC + ") is null", null);
                    return;
                }
                h0 h0Var = new h0();
                h0Var.f292782d = title;
                h0 h0Var2 = new h0();
                h0Var2.f292782d = strC;
                if (this.f164704v != null) {
                    h0Var.f292782d = title + " - " + strC;
                    pb0 pb0Var = this.f164704v;
                    o.d(pb0Var);
                    String text = pb0Var.getText();
                    if (text == null) {
                        text = "";
                    }
                    h0Var2.f292782d = text;
                }
                Bitmap bitmap = this.f164703u;
                boolean z17 = (bitmap == null || bitmap.isRecycled()) ? false : true;
                y74.c cVar = (y74.c) ((n) gVar).getValue();
                String str = (String) h0Var.f292782d;
                Object obj = h0Var2.f292782d;
                o.d(obj);
                String str2 = (String) obj;
                Bitmap bitmap2 = z17 ? this.f164703u : null;
                y yVar = this.f164696n;
                if (yVar == null) {
                    o.o("mSession");
                    throw null;
                }
                MediaSessionCompat$Token mediaSessionCompat$TokenB = yVar.b();
                o.f(mediaSessionCompat$TokenB, "getSessionToken(...)");
                cVar.c(kb0Var, i16, str, str2, bitmap2, mediaSessionCompat$TokenB);
                fz fzVarD3 = kb0Var.d();
                String strF = fzVarD3 != null ? fzVarD3.f() : null;
                if (z17 && o.b(this.f164702t, strF)) {
                    return;
                }
                if (strF != null && strF.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    this.f164702t = "";
                    this.f164703u = null;
                    return;
                } else {
                    String coverUrl = strF;
                    m mVar = new m(kb0Var, this, strF, i16, h0Var, h0Var2);
                    o.g(coverUrl, "coverUrl");
                    ((m0) ((qa0.t) n0.c(qa0.t.class))).Ca(coverUrl, null, 0, 500, 500, null, new d(mVar));
                    return;
                }
            }
        }
        m2.j("MicroMsg.TingMediaBrowserService", "call cancelNotification", null);
        m2.j("MicroMsg.TingMediaBrowserService", "real cancel notification ok, is not playable", null);
        this.f164702t = "";
        this.f164703u = null;
        ((y74.c) ((n) gVar).getValue()).a();
    }

    @Override // b94.z0
    public void H0(String listenId, pb0 pb0Var) throws Resources.NotFoundException {
        o.g(listenId, "listenId");
        this.f164704v = pb0Var;
        if (pb0Var != null) {
            String str = this.f164705w + " - " + this.f164706x;
            pb0 pb0Var2 = this.f164704v;
            o.d(pb0Var2);
            String text = pb0Var2.getText();
            q qVar = this.f164707y;
            qVar.e("android.media.metadata.DISPLAY_TITLE", str);
            qVar.d("android.media.metadata.TITLE", str);
            qVar.d("android.media.metadata.ARTIST", text);
            qVar.e("android.media.metadata.DISPLAY_SUBTITLE", text);
            y yVar = this.f164696n;
            if (yVar == null) {
                o.o("mSession");
                throw null;
            }
            yVar.g(this.f164707y.a());
        }
        G0(this.f164700r, this.f164701s);
    }

    public void R0(hc0 hc0Var) {
        kb0 kb0VarC;
        r rVar = r.f317237d;
        e2 e2VarH0 = rVar.h0();
        if (e2VarH0 == null) {
            return;
        }
        ka kaVarB = v4.b(e2VarH0);
        e2 e2VarH02 = rVar.h0();
        if (e2VarH02 == null || (kb0VarC = v4.c(e2VarH02)) == null) {
            return;
        }
        r0(kaVarB, kb0VarC);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Z0(int r17, gf5.kb0 r18, long r19, long r21) throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.media.TingMediaBrowserService.Z0(int, gf5.kb0, long, long):void");
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public long getStrongPointer() {
        return 0L;
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public long getWeakPointer() {
        return 0L;
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public boolean isProxy() {
        return false;
    }

    public final void j0() throws NoSuchFieldException, SecurityException {
        y yVar = this.f164696n;
        if (yVar == null) {
            o.o("mSession");
            throw null;
        }
        yVar.f(null, null);
        y yVar2 = this.f164696n;
        if (yVar2 == null) {
            o.o("mSession");
            throw null;
        }
        yVar2.d();
        b.g(l.f317229d);
    }

    @Override // u74.c
    public void k(boolean z16) {
        BaseObjectDef baseObjectDefH0;
        if (z16 || (baseObjectDefH0 = r.f317237d.h0()) == null) {
            return;
        }
        int iC = ((k2) baseObjectDefH0).c();
        ja jaVar = ka.f383150e;
        if (iC == 1) {
            ((do5.n) baseObjectDefH0).o0();
        }
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
    }

    public void o0(hc0 hc0Var, jc0 jc0Var, ka currentState, ic0 ic0Var) {
        kb0 kb0VarC;
        o.g(currentState, "currentState");
        e2 e2VarH0 = r.f317237d.h0();
        if (e2VarH0 == null || (kb0VarC = v4.c(e2VarH0)) == null) {
            kb0VarC = kb0.f241598q;
        }
        if (kb0VarC == null) {
            m2.e("MicroMsg.TingMediaBrowserService", "onPlayTaskStateChanged, tingItem is null", null);
            return;
        }
        if (ic0Var == ic0.Stop && hc0Var != null) {
            boolean z16 = false;
            if (jc0Var != null && jc0Var.f241299e == 5) {
                z16 = true;
            }
            if (z16) {
                m2.j("MicroMsg.TingMediaBrowserService", "onPlayTaskStateChanged skip load next tape stop event", null);
                return;
            }
        }
        r0(currentState, kb0VarC);
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public void onCreate() {
        Intent launchIntentForPackage;
        super.onCreate();
        m2.j("MicroMsg.TingMediaBrowserService", "onCreate", null);
        PackageManager packageManager = getPackageManager();
        PendingIntent activity = (packageManager == null || (launchIntentForPackage = packageManager.getLaunchIntentForPackage(getPackageName())) == null) ? null : PendingIntent.getActivity(this, 0, launchIntentForPackage, g0.a(0));
        y yVar = new y(this, "MicroMsg.TingMediaBrowserService");
        yVar.f(this.f164698p, null);
        p pVar = yVar.f4860a;
        ((android.support.v4.media.session.r) pVar).f4849a.setSessionActivity(activity);
        Bundle bundle = new Bundle();
        bundle.putBoolean("HMOS_MEDIA_CONTROLLER", true);
        ((android.support.v4.media.session.r) pVar).f4849a.setExtras(bundle);
        yVar.e(true);
        this.f164696n = yVar;
        g0(yVar.b());
        d0 d0Var = new d0();
        d0Var.f4830e = 1847L;
        this.f164697o = d0Var;
        r rVar = r.f317237d;
        e2 e2VarH0 = rVar.h0();
        kb0 kb0VarC = e2VarH0 != null ? v4.c(e2VarH0) : null;
        if (e2VarH0 != null && kb0VarC != null) {
            r0(v4.b(e2VarH0), kb0VarC);
        }
        i1 i1VarG0 = rVar.G0();
        i1VarG0.getClass();
        i1VarG0.f442473f.add(this);
        i1 i1VarG02 = rVar.G0();
        i1VarG02.getClass();
        i1VarG02.f442475h.add(this);
        i1 i1VarG03 = rVar.G0();
        i1VarG03.getClass();
        i1VarG03.f442474g.add(this);
        TingHeadsetChangeReceiver.f164692c.a().a(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.TingMediaBrowserService", "onDestroy", null);
        ((t0) t0.f344539d).A("MicroMsg.TingMediaBrowserService");
        r rVar = r.f317237d;
        i1 i1VarG0 = rVar.G0();
        i1VarG0.getClass();
        i1VarG0.f442473f.remove(this);
        i1 i1VarG02 = rVar.G0();
        i1VarG02.getClass();
        i1VarG02.f442475h.remove(this);
        i1 i1VarG03 = rVar.G0();
        i1VarG03.getClass();
        i1VarG03.f442474g.remove(this);
        this.f164702t = "";
        this.f164703u = null;
        TingHeadsetChangeReceiver.f164692c.a().c(this);
    }

    public final void r0(ka kaVar, kb0 kb0Var) {
        int iA = C.a(kaVar);
        if (this.f164700r != iA) {
            m2.j("MicroMsg.TingMediaBrowserService", "onStatusChanged systemState = " + iA, null);
        }
        this.f164701s = kb0Var;
        try {
            Z0(iA, kb0Var, -1L, -1L);
            G0(iA, kb0Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.TingMediaBrowserService", e16, "onStatusChanged", new Object[0]);
        }
        this.f164700r = iA;
        ((t0) t0.f344539d).A("MicroMsg.TingMediaBrowserService");
        if (iA == 2) {
            boolean zFa = ((i3) ((v8) n0.c(v8.class))).fa();
            ((k0) ((i0) n0.c(i0.class))).getClass();
            boolean zB = ji1.q.b();
            if (zFa || !zB) {
                m2.j("MicroMsg.TingMediaBrowserService", "begin pause notification runnable isInTing " + zFa + ", hasFloatPermission " + zB, null);
                u0 u0Var = t0.f344539d;
                u74.g gVar = (u74.g) ((n) this.B).getValue();
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                Objects.requireNonNull(gVar);
                t0Var.w(gVar, 300000L, "MicroMsg.TingMediaBrowserService");
            }
        }
    }

    @Override // z74.t
    public void t(a84.c player, long j16, long j17) {
        o.g(player, "player");
        if (Math.abs(j16 - this.f164699q) < 1000) {
            return;
        }
        this.f164699q = j16;
        try {
            e2 e2VarH0 = r.f317237d.h0();
            if (e2VarH0 != null) {
                int iA = C.a(v4.b(e2VarH0));
                kb0 kb0Var = this.f164701s;
                Z0(iA, kb0Var == null ? v4.c(e2VarH0) : kb0Var, j17, j16);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.TingMediaBrowserService", "onProgressChanged Error:" + e16.getLocalizedMessage(), null);
        }
    }

    @Override // z74.t
    public void x(a84.c player, int i16) {
        o.g(player, "player");
    }
}
