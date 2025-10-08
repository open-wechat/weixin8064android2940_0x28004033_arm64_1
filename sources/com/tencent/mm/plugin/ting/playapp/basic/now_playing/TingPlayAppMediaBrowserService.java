package com.tencent.mm.plugin.ting.playapp.basic.now_playing;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.d0;
import android.support.v4.media.session.p;
import android.support.v4.media.session.r;
import android.support.v4.media.session.y;
import androidx.media.MediaBrowserServiceCompat;
import bv4.n0;
import com.tencent.mm.plugin.ting.media.TingHeadsetChangeReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import do5.m;
import do5.n;
import eo.g0;
import gf5.fz;
import gf5.gc0;
import gf5.kb0;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import l84.a;
import l84.a0;
import l84.b0;
import l84.e;
import l84.j;
import l84.q;
import l84.t;
import l84.w;
import l84.x;
import oh5.g;
import oh5.h;
import rd5.t0;
import rd5.u0;
import s01.f;
import s74.m0;
import u74.c;
import urgen.ur_2BA9.UR_C8FE;
import v4.l;
import v4.z;
import vj.ja;
import vj.ka;
import vt.k0;
import wt.i0;
import y20.i;
import y74.d;
import zs4.b;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/ting/playapp/basic/now_playing/TingPlayAppMediaBrowserService;", "Landroidx/media/MediaBrowserServiceCompat;", "Ll84/x;", "Lu74/c;", "<init>", "()V", "l84/a", "l84/c", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingPlayAppMediaBrowserService extends MediaBrowserServiceCompat implements x, c {
    public static final a D = new a(null);
    public m A;
    public final g B;
    public final g C;

    /* renamed from: n */
    public final String f164731n = "MicroMsg.TingPlayAppMediaBrowserService:" + hashCode();

    /* renamed from: o */
    public final l84.g f164732o;

    /* renamed from: p */
    public y f164733p;

    /* renamed from: q */
    public d0 f164734q;

    /* renamed from: r */
    public q f164735r;

    /* renamed from: s */
    public t f164736s;

    /* renamed from: t */
    public String f164737t;

    /* renamed from: u */
    public Bitmap f164738u;

    /* renamed from: v */
    public g84.c f164739v;

    /* renamed from: w */
    public WeakPtr f164740w;

    /* renamed from: x */
    public gc0 f164741x;

    /* renamed from: y */
    public int f164742y;

    /* renamed from: z */
    public long f164743z;

    public TingPlayAppMediaBrowserService() {
        ((f) ((i) n0.c(i.class))).aa();
        this.f164732o = new l84.g(this);
        this.f164737t = "";
        new Bundle();
        this.B = h.a(new e(this));
        this.C = h.a(new l84.f(this));
    }

    public final void G0(WeakPtr weakPtr) {
        q qVar = this.f164735r;
        if (qVar != null) {
            if (o.b(qVar.f296719f, this.f164739v)) {
                return;
            }
        }
        q qVar2 = new q(this.f164739v, weakPtr);
        this.f164735r = qVar2;
        b.g(new l84.h(this, qVar2));
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public l T(String clientPackageName, int i16, Bundle bundle) {
        o.g(clientPackageName, "clientPackageName");
        return new l(this.f164731n, null);
    }

    public final void Z0(int i16, gc0 gc0Var) throws Resources.NotFoundException {
        fz fzVarD;
        int i17 = Build.VERSION.SDK_INT;
        String str = this.f164731n;
        if (i17 == 26) {
            m2.j(str, "api 26 disable notify", null);
            return;
        }
        if (i16 != 0) {
            if (i16 != 1) {
                if (gc0Var == null) {
                    m2.s(str, "updateSystemNotify playingInfo is null", null);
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
                Bitmap bitmap = this.f164738u;
                boolean z16 = (bitmap == null || bitmap.isRecycled()) ? false : true;
                t tVar = this.f164736s;
                if (tVar != null) {
                    Object element = h0Var.f292782d;
                    o.f(element, "element");
                    String str2 = (String) element;
                    Object obj = h0Var2.f292782d;
                    o.d(obj);
                    String str3 = (String) obj;
                    Bitmap bitmap2 = z16 ? this.f164738u : null;
                    y yVar = this.f164733p;
                    if (yVar == null) {
                        o.o("mSession");
                        throw null;
                    }
                    MediaSessionCompat$Token mediaSessionCompat$TokenB = yVar.b();
                    o.f(mediaSessionCompat$TokenB, "getSessionToken(...)");
                    tVar.d(gc0Var, i16, str2, str3, bitmap2, mediaSessionCompat$TokenB);
                }
                String strF = gc0Var.b().d().f();
                if (z16 && o.b(this.f164737t, strF)) {
                    return;
                }
                o.d(strF);
                if (strF.length() > 0) {
                    ((m0) ((qa0.t) n0.c(qa0.t.class))).Ca(strF, null, 0, 500, 500, null, new d(new j(gc0Var, this, strF, i16, h0Var, h0Var2)));
                    return;
                } else {
                    this.f164737t = "";
                    this.f164738u = null;
                    return;
                }
            }
        }
        m2.j(str, "call cancelNotification", null);
        m2.j(str, "real cancel notification ok, is not playable", null);
        this.f164737t = "";
        this.f164738u = null;
        t tVar2 = this.f164736s;
        if (tVar2 != null) {
            tVar2.a();
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public void a0(String parentId, z result) {
        o.g(parentId, "parentId");
        o.g(result, "result");
        result.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c1(int r8, gf5.gc0 r9, long r10, long r12) throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService.c1(int, gf5.gc0, long, long):void");
    }

    public final void j0() throws NoSuchFieldException, SecurityException {
        StringBuilder sb6 = new StringBuilder("disConnectSession bizType:");
        g84.c cVar = this.f164739v;
        sb6.append(cVar != null ? cVar.q() : null);
        m2.j(this.f164731n, sb6.toString(), null);
        b.g(new l84.h(this, null));
        y yVar = this.f164733p;
        if (yVar == null) {
            o.o("mSession");
            throw null;
        }
        yVar.d();
        b0 b0Var = b0.f296686a;
        b.g(a0.f296684d);
    }

    @Override // u74.c
    public void k(boolean z16) {
        m mVarO0;
        if (z16 || (mVarO0 = o0()) == null) {
            return;
        }
        int iC = mVarO0.c();
        ja jaVar = ka.f383150e;
        if (iC == 1) {
            ((n) mVarO0).o0();
        }
    }

    public final m o0() {
        do5.g gVar;
        m mVarG0;
        m mVar = this.A;
        if (mVar != null) {
            return mVar;
        }
        WeakPtr weakPtr = this.f164740w;
        if (weakPtr == null || (gVar = (do5.g) weakPtr.lock()) == null || (mVarG0 = ((do5.i) gVar).g0()) == null) {
            return null;
        }
        this.A = mVarG0;
        return mVarG0;
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public void onCreate() {
        Intent launchIntentForPackage;
        super.onCreate();
        Object[] objArr = {getPackageName()};
        String str = this.f164731n;
        m2.j(str, "onCreate %s", objArr);
        PackageManager packageManager = getPackageManager();
        PendingIntent activity = (packageManager == null || (launchIntentForPackage = packageManager.getLaunchIntentForPackage(getPackageName())) == null) ? null : PendingIntent.getActivity(this, 0, launchIntentForPackage, g0.a(0));
        y yVar = new y(this, str);
        this.f164733p = yVar;
        q qVar = this.f164735r;
        if (qVar == null) {
            G0(this.f164740w);
            qVar = this.f164735r;
        }
        yVar.f(qVar, null);
        p pVar = yVar.f4860a;
        ((r) pVar).f4849a.setSessionActivity(activity);
        Bundle bundle = new Bundle();
        bundle.putBoolean("HMOS_MEDIA_CONTROLLER", true);
        ((r) pVar).f4849a.setExtras(bundle);
        yVar.e(true);
        y yVar2 = this.f164733p;
        if (yVar2 == null) {
            o.o("mSession");
            throw null;
        }
        g0(yVar2.b());
        d0 d0Var = new d0();
        d0Var.f4830e = 1847L;
        this.f164734q = d0Var;
        WeakPtr weakPtr = this.f164740w;
        g84.c cVar = this.f164739v;
        gc0 gc0Var = this.f164741x;
        if (weakPtr != null && cVar != null && gc0Var != null) {
            r0(cVar, weakPtr, gc0Var);
        }
        TingHeadsetChangeReceiver.f164692c.a().a(this);
        b0.f296690e.add(this);
        w wVar = b0.f296691f;
        if (wVar != null) {
            r0(wVar.f296736a, wVar.f296737b, wVar.f296738c);
        }
    }

    @Override // android.app.Service
    public void onDestroy() throws NoSuchFieldException, SecurityException {
        String str = this.f164731n;
        StringBuilder sb6 = new StringBuilder("disConnectSession bizType:");
        g84.c cVar = this.f164739v;
        sb6.append(cVar != null ? cVar.q() : null);
        m2.j(str, sb6.toString(), null);
        super.onDestroy();
        m mVarO0 = o0();
        if (mVarO0 != null) {
            UR_C8FE.UR_655E(((n) mVarO0).getCppPointer(), this.f164732o);
        }
        b0 b0Var = b0.f296686a;
        b0.f296690e.remove(this);
        this.A = null;
        ((t0) t0.f344539d).A(this.f164731n);
        this.f164737t = "";
        this.f164738u = null;
        TingHeadsetChangeReceiver.f164692c.a().c(this);
        y yVar = this.f164733p;
        if (yVar == null) {
            o.o("mSession");
            throw null;
        }
        yVar.d();
        b.g(a0.f296684d);
    }

    public void r0(g84.c playAppConfig, WeakPtr playAppRef, gc0 playingInfo) {
        o.g(playAppConfig, "playAppConfig");
        o.g(playAppRef, "playAppRef");
        o.g(playingInfo, "playingInfo");
        m2.j(this.f164731n, "onPlayingInfoUpdate playAppRef: " + playAppRef + ", tingBizType: " + playAppConfig.q() + ", playingInfo.status: " + playingInfo.f240304e, null);
        if (!o.b(this.f164739v, playAppConfig)) {
            this.f164739v = playAppConfig;
            if (playingInfo.f240304e == 0) {
                m2.s(this.f164731n, "onPlayingInfoUpdate playTask is idle, don't need to recreate notification manager bizType:" + playAppConfig.q(), null);
                return;
            }
            t tVar = this.f164736s;
            if (tVar != null) {
                tVar.a();
            }
            this.f164736s = new t(this, this.f164739v, this.f164740w);
        }
        if (!o.b(this.f164740w, playAppRef)) {
            m2.j(this.f164731n, "onPlayingInfoUpdate update playApp: " + playAppRef, null);
            m mVarO0 = o0();
            l84.g gVar = this.f164732o;
            if (mVarO0 != null) {
                UR_C8FE.UR_B318(((n) mVarO0).getCppPointer(), gVar);
            }
            do5.g gVar2 = (do5.g) playAppRef.lock();
            this.A = gVar2 != null ? ((do5.i) gVar2).g0() : null;
            this.f164740w = playAppRef;
            m mVarO02 = o0();
            if (mVarO02 != null) {
                UR_C8FE.UR_B318(((n) mVarO02).getCppPointer(), gVar);
            }
            G0(playAppRef);
        }
        this.f164741x = playingInfo;
        m mVarO03 = o0();
        if (mVarO03 == null) {
            return;
        }
        int iA = D.a(((n) mVarO03).q1());
        if (this.f164742y != iA) {
            m2.j(this.f164731n, "onStatusChanged systemState = " + iA, null);
        }
        try {
            c1(iA, playingInfo, -1L, -1L);
            Z0(iA, playingInfo);
        } catch (Exception e16) {
            m2.n(this.f164731n, e16, "onStatusChanged", new Object[0]);
        }
        this.f164742y = iA;
        ((t0) t0.f344539d).A(this.f164731n);
        if (iA == 2) {
            ((k0) ((i0) n0.c(i0.class))).getClass();
            boolean zB = ji1.q.b();
            if (zB) {
                return;
            }
            m2.j(this.f164731n, "begin pause notification runnable, hasFloatPermission " + zB, null);
            u0 u0Var = t0.f344539d;
            l84.c cVar = (l84.c) ((oh5.n) this.C).getValue();
            String str = this.f164731n;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            Objects.requireNonNull(cVar);
            t0Var.w(cVar, 300000L, str);
        }
    }
}
