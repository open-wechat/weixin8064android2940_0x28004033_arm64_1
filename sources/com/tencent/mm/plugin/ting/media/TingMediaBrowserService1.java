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
import android.support.v4.media.session.y;
import b94.e2;
import b94.k2;
import b94.n1;
import b94.p1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.WeakPtr;
import do5.n;
import eo.g0;
import f74.v4;
import g84.a;
import g84.b;
import gf5.fz;
import gf5.gc0;
import gf5.kb0;
import gf5.pb0;
import i84.e;
import i84.p;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import pa0.r3;
import rd5.t0;
import s01.f;
import s74.m0;
import u74.c;
import u74.r;
import u74.s;
import u74.t;
import u74.v;
import vj.c9;
import vj.ja;
import vj.ka;
import y20.i;
import y74.d;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/ting/media/TingMediaBrowserService1;", "Lcom/tencent/mm/plugin/ting/media/BaseTingMediaBrowserService;", "Lg84/b;", "Lg84/a;", "Lu74/c;", "<init>", "()V", "u74/o", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingMediaBrowserService1 extends BaseTingMediaBrowserService implements b, a, c {
    public static final /* synthetic */ int H = 0;
    public e2 A;
    public pb0 B;
    public String C;
    public String D;
    public q E;
    public final g F;
    public final g G;

    /* renamed from: n */
    public final s f164709n;

    /* renamed from: o */
    public y f164710o;

    /* renamed from: p */
    public d0 f164711p;

    /* renamed from: q */
    public e f164712q;

    /* renamed from: r */
    public i84.a f164713r;

    /* renamed from: s */
    public String f164714s;

    /* renamed from: t */
    public Bitmap f164715t;

    /* renamed from: u */
    public g74.a f164716u;

    /* renamed from: v */
    public g84.c f164717v;

    /* renamed from: w */
    public WeakPtr f164718w;

    /* renamed from: x */
    public gc0 f164719x;

    /* renamed from: y */
    public int f164720y;

    /* renamed from: z */
    public long f164721z;

    public TingMediaBrowserService1() {
        ((f) ((i) n0.c(i.class))).aa();
        r3 r3Var = (r3) ((c9) n0.c(c9.class));
        r3Var.getClass();
        r3Var.f326065d.add(this);
        r3 r3Var2 = (r3) ((c9) n0.c(c9.class));
        r3Var2.getClass();
        r3Var2.f326066e.add(this);
        this.f164709n = new s(this);
        this.f164714s = "";
        this.C = "";
        this.D = "";
        this.E = new q();
        this.F = h.a(new u74.q(this));
        this.G = h.a(new r(this));
    }

    public void G0(WeakPtr weakPtr) {
        WeakPtr weakPtr2;
        n1 n1Var;
        e2 e2VarO0;
        int iOrdinal;
        m2.j("MicroMsg.TingMediaBrowserService1", "onPlayingInfoUpdate update playApp: " + weakPtr, null);
        e2 e2VarO02 = o0();
        s sVar = this.f164709n;
        if (e2VarO02 != null) {
            ((k2) e2VarO02).m1(sVar);
        }
        if (weakPtr != null) {
            n1 n1Var2 = (n1) weakPtr.lock();
            this.A = n1Var2 != null ? ((p1) n1Var2).o0() : null;
            weakPtr2 = weakPtr;
        } else {
            weakPtr2 = null;
        }
        this.f164718w = weakPtr2;
        int i16 = 0;
        if (weakPtr2 != null && (n1Var = (n1) weakPtr2.lock()) != null && (e2VarO0 = ((p1) n1Var).o0()) != null && (iOrdinal = v4.b(e2VarO0).ordinal()) != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                i16 = 3;
            } else if (iOrdinal == 3) {
                i16 = 2;
            }
        }
        this.f164720y = i16;
        this.B = null;
        e2 e2VarO03 = o0();
        if (e2VarO03 != null) {
            ((k2) e2VarO03).w0(sVar);
        }
        i84.a aVar = this.f164713r;
        if (aVar != null) {
            ((i84.h) aVar).f268343c = weakPtr;
        }
        Z0(weakPtr);
    }

    public final void Z0(WeakPtr weakPtr) {
        e eVar = this.f164712q;
        if (eVar != null && eVar.l() == this.f164716u) {
            e eVar2 = this.f164712q;
            if (eVar2 != null) {
                m2.j("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "updatePlayApp playAppRef: " + weakPtr, null);
                eVar2.f268334f = weakPtr;
                return;
            }
            return;
        }
        g74.a aVar = this.f164716u;
        if (aVar == g74.a.f236589f) {
            m2.j("MicroMsg.TingMediaBrowserService1", "updateMediaSessionCallback create media session callback, playAppRef: " + weakPtr, null);
            r84.h hVar = new r84.h(weakPtr);
            this.f164712q = hVar;
            zs4.b.g(new t(this, hVar));
            return;
        }
        g84.c cVar = this.f164717v;
        if (cVar == null || aVar == null) {
            this.f164712q = null;
            return;
        }
        m2.j("MicroMsg.TingMediaBrowserService1", "updateMediaSessionCallback create media session callback, playAppRef: " + weakPtr, null);
        if (aVar == g74.a.f236590g) {
            this.f164712q = new n84.g(weakPtr, cVar);
        } else {
            this.f164712q = new n84.s(weakPtr, cVar, aVar);
        }
        zs4.b.g(new t(this, this.f164712q));
    }

    public final void c1(int i16, gc0 gc0Var) throws Resources.NotFoundException {
        fz fzVarD;
        if (Build.VERSION.SDK_INT == 26) {
            m2.j("MicroMsg.TingMediaBrowserService1", "api 26 disable notify", null);
            return;
        }
        if (i16 != 0) {
            if (i16 != 1) {
                if (gc0Var == null) {
                    m2.s("MicroMsg.TingMediaBrowserService1", "updateSystemNotify playingInfo is null", null);
                    return;
                }
                String title = gc0Var.b().d().getTitle();
                kb0 kb0VarB = gc0Var.b();
                String title2 = (kb0VarB == null || (fzVarD = kb0VarB.d()) == null) ? null : fzVarD.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                h0 h0Var = new h0();
                h0Var.f292782d = title;
                h0 h0Var2 = new h0();
                h0Var2.f292782d = title2;
                if (this.B != null) {
                    h0Var.f292782d = title + " - " + title2;
                    pb0 pb0Var = this.B;
                    o.d(pb0Var);
                    String text = pb0Var.getText();
                    if (text == null) {
                        text = "";
                    }
                    h0Var2.f292782d = text;
                }
                Bitmap bitmap = this.f164715t;
                boolean z16 = (bitmap == null || bitmap.isRecycled()) ? false : true;
                i84.a aVar = this.f164713r;
                if (aVar != null) {
                    Object element = h0Var.f292782d;
                    o.f(element, "element");
                    String str = (String) element;
                    Object obj = h0Var2.f292782d;
                    o.d(obj);
                    String str2 = (String) obj;
                    Bitmap bitmap2 = z16 ? this.f164715t : null;
                    y yVar = this.f164710o;
                    if (yVar == null) {
                        o.o("mSession");
                        throw null;
                    }
                    MediaSessionCompat$Token mediaSessionCompat$TokenB = yVar.b();
                    o.f(mediaSessionCompat$TokenB, "getSessionToken(...)");
                    ((i84.h) aVar).e(gc0Var, i16, str, str2, bitmap2, mediaSessionCompat$TokenB);
                }
                String strF = gc0Var.b().d().f();
                if (z16 && o.b(this.f164714s, strF)) {
                    return;
                }
                o.d(strF);
                if (strF.length() > 0) {
                    ((m0) ((qa0.t) n0.c(qa0.t.class))).Ca(strF, null, 0, 500, 500, null, new d(new v(gc0Var, this, strF, i16, h0Var, h0Var2)));
                    return;
                } else {
                    this.f164714s = "";
                    this.f164715t = null;
                    return;
                }
            }
        }
        m2.j("MicroMsg.TingMediaBrowserService1", "call cancelNotification", null);
        m2.j("MicroMsg.TingMediaBrowserService1", "real cancel notification ok, is not playable", null);
        this.f164714s = "";
        this.f164715t = null;
        i84.a aVar2 = this.f164713r;
        if (aVar2 != null) {
            ((i84.h) aVar2).a();
        }
    }

    public final void j0() throws NoSuchFieldException, SecurityException {
        m2.j("MicroMsg.TingMediaBrowserService1", "disConnectSession bizType:" + this.f164716u, null);
        zs4.b.g(new t(this, null));
        y yVar = this.f164710o;
        if (yVar == null) {
            o.o("mSession");
            throw null;
        }
        yVar.d();
        zs4.b.g(p.f268358d);
    }

    @Override // u74.c
    public void k(boolean z16) {
        BaseObjectDef baseObjectDefO0;
        if (z16 || (baseObjectDefO0 = o0()) == null) {
            return;
        }
        int iC = ((k2) baseObjectDefO0).c();
        ja jaVar = ka.f383150e;
        if (iC == 1) {
            ((n) baseObjectDefO0).o0();
        }
    }

    public final e2 o0() {
        n1 n1Var;
        e2 e2VarO0;
        e2 e2Var = this.A;
        if (e2Var != null) {
            return e2Var;
        }
        WeakPtr weakPtr = this.f164718w;
        if (weakPtr == null || (n1Var = (n1) weakPtr.lock()) == null || (e2VarO0 = ((p1) n1Var).o0()) == null) {
            return null;
        }
        this.A = e2VarO0;
        return e2VarO0;
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public void onCreate() {
        Intent launchIntentForPackage;
        super.onCreate();
        m2.j("MicroMsg.TingMediaBrowserService1", "onCreate %s", getPackageName());
        PackageManager packageManager = getPackageManager();
        PendingIntent activity = (packageManager == null || (launchIntentForPackage = packageManager.getLaunchIntentForPackage(getPackageName())) == null) ? null : PendingIntent.getActivity(this, 0, launchIntentForPackage, g0.a(0));
        y yVar = new y(this, "MicroMsg.TingMediaBrowserService1");
        this.f164710o = yVar;
        e eVar = this.f164712q;
        if (eVar == null) {
            Z0(this.f164718w);
            eVar = this.f164712q;
        }
        yVar.f(eVar, null);
        android.support.v4.media.session.p pVar = yVar.f4860a;
        ((android.support.v4.media.session.r) pVar).f4849a.setSessionActivity(activity);
        Bundle bundle = new Bundle();
        bundle.putBoolean("HMOS_MEDIA_CONTROLLER", true);
        ((android.support.v4.media.session.r) pVar).f4849a.setExtras(bundle);
        yVar.e(true);
        y yVar2 = this.f164710o;
        if (yVar2 == null) {
            o.o("mSession");
            throw null;
        }
        g0(yVar2.b());
        d0 d0Var = new d0();
        g74.a aVar = g74.a.f236588e;
        d0Var.f4830e = 1847L;
        this.f164711p = d0Var;
        g74.a aVar2 = this.f164716u;
        gc0 gc0Var = this.f164719x;
        if (aVar2 != null && gc0Var != null) {
            r0(this.f164718w, aVar2, gc0Var);
        }
        TingHeadsetChangeReceiver.f164692c.a().a(this);
    }

    @Override // android.app.Service
    public void onDestroy() throws NoSuchFieldException, SecurityException {
        m2.j("MicroMsg.TingMediaBrowserService1", "onDestroy bizType:" + this.f164716u, null);
        super.onDestroy();
        e2 e2VarO0 = o0();
        if (e2VarO0 != null) {
            ((k2) e2VarO0).m1(this.f164709n);
        }
        r3 r3Var = (r3) ((c9) n0.c(c9.class));
        r3Var.getClass();
        r3Var.f326065d.remove(this);
        this.A = null;
        ((t0) t0.f344539d).A("MicroMsg.TingMediaBrowserService1");
        this.f164714s = "";
        this.f164715t = null;
        TingHeadsetChangeReceiver.f164692c.a().c(this);
        y yVar = this.f164710o;
        if (yVar == null) {
            o.o("mSession");
            throw null;
        }
        yVar.d();
        zs4.b.g(p.f268358d);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q1(int r17, gf5.gc0 r18, long r19, long r21) throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.media.TingMediaBrowserService1.q1(int, gf5.gc0, long, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r0(com.tencent.unit_rc.WeakPtr r13, g74.a r14, gf5.gc0 r15) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.media.TingMediaBrowserService1.r0(com.tencent.unit_rc.WeakPtr, g74.a, gf5.gc0):void");
    }
}
