package com.tencent.mm.plugin.finder.replay;

import aj0.c;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import bk2.i;
import bk2.u1;
import bk2.y1;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ka;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.wc;
import com.tencent.mm.plugin.finder.live.plugin.xb0;
import com.tencent.mm.plugin.finder.live.plugin.y60;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.live.widget.n40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import di5.a;
import dk2.j;
import ek2.a0;
import ek2.b0;
import ek2.c0;
import ek2.d0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ka2.w;
import kotlin.Metadata;
import oh5.g;
import oh5.h;
import oh5.n;
import to.l;
import wq4.dy3;
import xd2.m;
import xd2.p;
import xi0.d;
import xi0.f;
import xj2.e0;
import xj2.f0;
import xj2.g0;
import xj2.h0;
import xj2.i0;
import xj2.j0;
import xj2.k1;
import xj2.k2;
import xj2.n1;
import xj2.o;
import xj2.p0;
import xj2.u0;
import xj2.x;
import xj2.y;
import yj2.o0;
import yj2.z0;
import zd2.d4;
import zd2.v0;
import zd2.x0;
import zs4.b;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010%\u001a\u00020\b\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\u0006\u0010(\u001a\u00020\u0003\u00a2\u0006\u0004\b)\u0010*B\u0019\b\u0016\u0012\u0006\u0010%\u001a\u00020\b\u0012\u0006\u0010'\u001a\u00020&\u00a2\u0006\u0004\b)\u0010+J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0010\u001a\u0004\b\"\u0010#\u00a8\u0006,"}, d2 = {"Lcom/tencent/mm/plugin/finder/replay/FinderLiveReplayPluginLayout;", "Lcom/tencent/mm/plugin/finder/live/view/k0;", "Lek2/b0;", "", "getRelativeLayoutId", "Lei0/v0;", "getTRTCLiveCore", "getLiveRole", "Landroid/content/Context;", "getUIContext", "Lek2/d0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setUIClickListener", "Lxj2/k2;", "h", "Loh5/g;", "getSeiProcessViewCallbackProxy", "()Lxj2/k2;", "seiProcessViewCallbackProxy", "Lyj2/z0;", "i", "getVideoPlayLifecycleProxy", "()Lyj2/z0;", "videoPlayLifecycleProxy", "m", "Lek2/d0;", "getUiClickListener", "()Lek2/d0;", "setUiClickListener", "(Lek2/d0;)V", "uiClickListener", "Lxj2/p0;", "n", "getHelper", "()Lxj2/p0;", "helper", "context", "Landroid/util/AttributeSet;", "attr", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveReplayPluginLayout extends k0 implements b0 {

    /* renamed from: d */
    public final o f117974d;

    /* renamed from: e */
    public final y f117975e;

    /* renamed from: f */
    public final a f117976f;

    /* renamed from: g */
    public final a f117977g;

    /* renamed from: h, reason: from kotlin metadata */
    public final g seiProcessViewCallbackProxy;

    /* renamed from: i, reason: from kotlin metadata */
    public final g videoPlayLifecycleProxy;

    /* renamed from: m, reason: from kotlin metadata */
    public d0 uiClickListener;

    /* renamed from: n, reason: from kotlin metadata */
    public final g helper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveReplayPluginLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, null, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        MMActivity mMActivity = (MMActivity) context;
        this.f117974d = new o(mMActivity, i0.f424146d);
        this.f117975e = new y(mMActivity);
        this.f117976f = new f0(this);
        this.f117977g = new g0(this);
        this.seiProcessViewCallbackProxy = h.a(new j0(this));
        this.videoPlayLifecycleProxy = h.a(new xj2.k0(this));
        this.helper = h.a(new e0(this));
    }

    private final p0 getHelper() {
        return (p0) ((n) this.helper).getValue();
    }

    private final k2 getSeiProcessViewCallbackProxy() {
        return (k2) ((n) this.seiProcessViewCallbackProxy).getValue();
    }

    private final z0 getVideoPlayLifecycleProxy() {
        return (z0) ((n) this.videoPlayLifecycleProxy).getValue();
    }

    public static void r(FinderLiveReplayPluginLayout finderLiveReplayPluginLayout, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            z18 = false;
        }
        finderLiveReplayPluginLayout.f117975e.g(z16, z17, z18);
    }

    @Override // ek2.c0
    public void a(boolean z16, List list, List list2) {
        yj2.o oVar;
        l lVar;
        i iVar = (i) getPlugin(i.class);
        if (iVar == null || list == null) {
            return;
        }
        if (z16 && (oVar = iVar.f16719s) != null && (lVar = ((o0) oVar).i().f366092d.f366070i) != null) {
            lVar.b();
        }
        yj2.o oVar2 = iVar.f16719s;
        if (oVar2 != null) {
            ((o0) oVar2).c(list, "onBulletIncrease");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01af  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void activate(xd2.m r13, boolean r14, boolean r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout.activate(xd2.m, boolean, boolean):void");
    }

    @Override // ek2.c0
    public void b(int i16) {
        u1 u1Var;
        a0 a0Var;
        w wVar;
        xb0 xb0Var;
        if (((zd2.g0) business(zd2.g0.class)).G3()) {
            getWarnningCountWidget().b();
            showBlurBg();
            fillBlurBg(((v0) business(v0.class)).f444185n, true);
            xb0 xb0Var2 = (xb0) getPlugin(xb0.class);
            if ((xb0Var2 != null && xb0Var2.u0() == 0) && (xb0Var = (xb0) getPlugin(xb0.class)) != null) {
                xb0Var.K0(8);
            }
            w wVar2 = (w) getPlugin(w.class);
            if ((wVar2 != null && wVar2.u0() == 0) && (wVar = (w) getPlugin(w.class)) != null) {
                wVar.K0(8);
            }
        } else {
            if (i16 == 1 && (u1Var = (u1) getPlugin(u1.class)) != null && (a0Var = u1Var.f16795q) != null) {
                a0Var.f221889a.K();
            }
            y yVar = this.f117975e;
            yVar.getClass();
            b.g(new x(yVar));
        }
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            y1Var.u1();
        }
        ka kaVar = (ka) getPlugin(ka.class);
        if (kaVar != null) {
            kaVar.u1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void bindData(m data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (((x0) data.f422691e.a(x0.class)).f444313m == 0) {
            n1.f424198a.c(data, 2);
        }
        super.bindData(data);
        k0.fillBlurBg$default(this, ((v0) business(v0.class)).f444185n, false, 2, null);
        showBlurBg();
        ((r62.l) business(r62.l.class)).B3();
        this.f117974d.g(this);
        this.f117975e.f(this);
        k0.Companion.getClass();
        m2.j(k0.TAG, "bindData bgInfo:" + getBgInfo() + '!', null);
    }

    @Override // ek2.c0
    public void c(int i16, int i17) {
        if (((j) business(j.class)).f212120f) {
            return;
        }
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            y1Var.x1(i16);
        }
        if (((zd2.g0) business(zd2.g0.class)).G3()) {
            wc wcVar = (wc) getPlugin(wc.class);
            if (wcVar != null) {
                dy3 dy3Var = new dy3();
                dy3Var.set(0, 1);
                dy3Var.set(2, Integer.valueOf(j.I3((j) business(j.class), 0, 1, null)));
                int integer = dy3Var.getInteger(2);
                if (integer > i17) {
                    integer = i17;
                }
                dy3Var.set(1, Integer.valueOf(integer - i16));
                if (wcVar.B || i16 <= 0 || i17 <= 0 || dy3Var.getInteger(1) > 0 || wcVar.Z0()) {
                    wcVar.D1(dy3Var);
                } else {
                    k0.Companion.getClass();
                    m2.j(k0.TAG, "updatePlayProgress offset:" + i16 + ",total:" + i17 + ",time_limit:" + dy3Var.getInteger(2), null);
                    c.e(this, aj0.b.I4, null, 2, null);
                }
            }
            int iI3 = j.I3((j) business(j.class), 0, 1, null);
            if (((j) business(j.class)).f212129r >= iI3) {
                n40 warnningCountWidget = getWarnningCountWidget();
                if (iI3 <= i17) {
                    i17 = iI3;
                }
                warnningCountWidget.a(i17 - i16);
            }
        }
    }

    @Override // ek2.c0
    public void d() {
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            y1Var.v1();
        }
    }

    @Override // ek2.c0
    public void f() {
        k0.fillBlurBg$default(this, ((v0) business(v0.class)).f444185n, false, 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public int getLiveRole() {
        return 0;
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public int getRelativeLayoutId() {
        return R.layout.dao;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public ei0.v0 getTRTCLiveCore() {
        return null;
    }

    @Override // ek2.b0
    public Context getUIContext() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    public final d0 getUiClickListener() {
        return this.uiClickListener;
    }

    @Override // ek2.c0
    public void i(int i16) {
        wc wcVar;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy;
        hideLoadingLayer(false);
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            y1Var.x1(i16);
        }
        y1 y1Var2 = (y1) getPlugin(y1.class);
        if (y1Var2 != null) {
            y1Var2.v1();
        }
        ka kaVar = (ka) getPlugin(ka.class);
        if (kaVar != null && (finderLiveThumbPlayerProxy = kaVar.f107148s) != null) {
            if (!(finderLiveThumbPlayerProxy.f118000n == 6)) {
                finderLiveThumbPlayerProxy = null;
            }
            if (finderLiveThumbPlayerProxy != null) {
                finderLiveThumbPlayerProxy.play();
            }
        }
        if (!((zd2.g0) business(zd2.g0.class)).G3() || (wcVar = (wc) getPlugin(wc.class)) == null || i16 > 0 || wcVar.u0() != 0) {
            return;
        }
        wcVar.w1(true);
    }

    @Override // ek2.c0
    public void j(int i16) {
        u1 u1Var;
        a0 a0Var;
        if (((zd2.g0) business(zd2.g0.class)).G3()) {
            getWarnningCountWidget().b();
        }
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            y1Var.u1();
        }
        if (i16 == 1 && (u1Var = (u1) getPlugin(u1.class)) != null && (a0Var = u1Var.f16795q) != null) {
            a0Var.f221889a.K();
        }
        y yVar = this.f117975e;
        yVar.getClass();
        b.g(new x(yVar));
        ka kaVar = (ka) getPlugin(ka.class);
        if (kaVar != null) {
            kaVar.u1();
        }
    }

    @Override // ek2.c0
    public void k() {
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            Drawable drawable = y1Var.f3734d.getContext().getDrawable(R.raw.icons_filled_play);
            gk.f(drawable, -1);
            y1Var.f16815r.setImageDrawable(drawable);
            y1Var.w1();
        }
        ka kaVar = (ka) getPlugin(ka.class);
        if (kaVar != null) {
            kaVar.u1();
        }
    }

    @Override // ek2.c0
    public void l(int i16, int i17) {
        xb0 xb0Var;
        a0 a0Var;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy;
        this.f117974d.h(i16, i17);
        u1 u1Var = (u1) getPlugin(u1.class);
        if (u1Var != null) {
            u1Var.s1();
        }
        u1 u1Var2 = (u1) getPlugin(u1.class);
        if (u1Var2 != null && (a0Var = u1Var2.f16795q) != null && (finderLiveThumbPlayerProxy = a0Var.f221889a) != null) {
            finderLiveThumbPlayerProxy.postDelayed(new h0(finderLiveThumbPlayerProxy, this), 100L);
        }
        if (((j) business(j.class)).f212124m == 3 || (xb0Var = (xb0) getPlugin(xb0.class)) == null) {
            return;
        }
        xb0Var.w1(((v0) business(v0.class)).M6(), false);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void mount() {
        super.mount();
        xi0.h hVar = xi0.h.f423953a;
        hVar.c(name(), this.f117976f);
        hVar.d(name(), this.f117977g);
    }

    @Override // xi0.g
    public void onAcceptLiveMic(xi0.a info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, xi0.g
    public void onAnchorCallInterruption(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, xi0.g
    public void onAnchorConnectionChange(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onApplyLiveMic(xi0.b info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onBanLiveComment(xi0.c info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // xi0.g
    public void onBattleApply() {
    }

    @Override // xi0.g
    public void onBattleClose() {
    }

    @Override // xi0.g
    public void onBattleDismiss() {
    }

    @Override // xi0.g
    public void onBattleEnd() {
    }

    @Override // xi0.g
    public void onBattleStart() {
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void onCallStateChanged(int i16, String incomingNumber) {
        kotlin.jvm.internal.o.g(incomingNumber, "incomingNumber");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onCloseApplyLiveMic(d info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // xi0.g
    public void onCloseLiveMic(f info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (x8.D0(((v0) business(v0.class)).k5(), info.f423951d)) {
            int i16 = info.f423952e;
            k0.Companion.getClass();
            m2.j(k0.TAG, "onCloseLinkMicSelf micType:" + i16, null);
            return;
        }
        int i17 = info.f423952e;
        k0.Companion.getClass();
        m2.j(k0.TAG, "onCloseLinkMicOthers micType:" + i17, null);
        if (((v0) business(v0.class)).C3() == 0 || ((v0) business(v0.class)).C3() != 1) {
            return;
        }
        List list = ((d4) business(d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext() && !x8.D0(((p) it.next()).f422719a, ((v0) business(v0.class)).k5())) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onLiveEventCallback(int i16, Bundle bundle) {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onLiveMicSucc(xi0.j info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onOnlineLiveList(xi0.n info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    public final void q() {
        LinkedList linkedList;
        this.f117974d.f();
        y yVar = this.f117975e;
        y60 y60Var = yVar.f424257l;
        if (y60Var != null && (linkedList = y60Var.f109095t) != null) {
            linkedList.clear();
        }
        wc wcVar = yVar.f424258m;
        if (wcVar != null) {
            wcVar.K0(8);
        }
        i iVar = yVar.f424259n;
        if (iVar != null) {
            iVar.K0(8);
        }
        bk2.n1 n1Var = yVar.f424260o;
        if (n1Var != null) {
            n1Var.K0(8);
        }
        vf vfVar = yVar.f424256k;
        if (vfVar != null) {
            vfVar.K0(8);
        }
        sg sgVar = yVar.f424254i;
        if (sgVar != null) {
            sgVar.K0(8);
        }
        xb0 xb0Var = yVar.f424252g;
        if (xb0Var != null) {
            xb0Var.K0(8);
        }
        za0 za0Var = yVar.f424251f;
        if (za0Var != null) {
            za0Var.K0(8);
        }
        u0 u0Var = k1.f424159r;
        u0Var.a().s(getSeiProcessViewCallbackProxy());
        k1 k1VarA = u0Var.a();
        z0 proxy = getVideoPlayLifecycleProxy();
        kotlin.jvm.internal.o.g(proxy, "proxy");
        m2.j("FinderLiveReplayService", "unregisterVideoLifecycleProxy:" + proxy.hashCode(), null);
        k1VarA.f424172k.remove(proxy);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void release() {
    }

    @Override // ek2.b0
    public void setUIClickListener(d0 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.uiClickListener = listener;
    }

    public final void setUiClickListener(d0 d0Var) {
        this.uiClickListener = d0Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public void statusChange(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.statusChange(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 130) {
            onScreenClear(bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR") : false);
            return;
        }
        if (iOrdinal == 223) {
            getHelper().c(getBuContext(), true, false);
            k0.hideLoadingLayer$default(this, false, 1, null);
        } else {
            if (iOrdinal != 224) {
                return;
            }
            c0.g(this, 0, 1, null);
            u1 u1Var = (u1) getPlugin(u1.class);
            if (u1Var != null) {
                u1Var.w1();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void unMount() {
        super.unMount();
        xi0.h.f423953a.e();
    }

    @Override // ek2.b0
    public com.tencent.mm.plugin.finder.live.plugin.i y(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        return super.getPlugin(modelClass);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveReplayPluginLayout(Context context, AttributeSet attr) {
        this(context, attr, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attr, "attr");
    }
}
