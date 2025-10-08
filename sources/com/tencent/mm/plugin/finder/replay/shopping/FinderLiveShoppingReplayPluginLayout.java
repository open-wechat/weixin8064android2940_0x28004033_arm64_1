package com.tencent.mm.plugin.finder.replay.shopping;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import bk2.u1;
import bk2.y1;
import ck2.d;
import ck2.f;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.i;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import dk2.j;
import ek2.a0;
import ek2.b0;
import ek2.d0;
import java.util.Iterator;
import java.util.List;
import ka2.w;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import xd2.m;
import xd2.p;
import xi0.a;
import xj2.b;
import xj2.k1;
import xj2.k2;
import xj2.u0;
import zd2.d4;
import zd2.v0;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u001b\u001a\u00020\b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/finder/replay/shopping/FinderLiveShoppingReplayPluginLayout;", "Lck2/f;", "Lek2/b0;", "Lei0/v0;", "getTRTCLiveCore", "", "getRelativeLayoutId", "getLiveRole", "Landroid/content/Context;", "getUIContext", "Lek2/d0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setUIClickListener", "Lxj2/k2;", "g", "Loh5/g;", "getSeiProcessViewCallbackProxy", "()Lxj2/k2;", "seiProcessViewCallbackProxy", "h", "Lek2/d0;", "getUiClickListener", "()Lek2/d0;", "setUiClickListener", "(Lek2/d0;)V", "uiClickListener", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveShoppingReplayPluginLayout extends f implements b0 {

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g seiProcessViewCallbackProxy;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public d0 uiClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingReplayPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, null, attributeSet);
        o.g(context, "context");
        this.seiProcessViewCallbackProxy = h.a(new d(this));
    }

    private final k2 getSeiProcessViewCallbackProxy() {
        return (k2) ((n) this.seiProcessViewCallbackProxy).getValue();
    }

    @Override // ek2.c0
    public void a(boolean z16, List list, List list2) {
    }

    @Override // ek2.c0
    public void b(int i16) {
        s(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void bindData(m data) {
        o.g(data, "data");
        super.bindData(data);
        k0.fillBlurBg$default(this, ((v0) business(v0.class)).f444185n, false, 2, null);
        getShoppingReplayBaseUIC().g(this);
        getShoppingReplayDecorateUIC().f(this);
    }

    @Override // ek2.c0
    public void c(int i16, int i17) {
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            y1Var.x1(i16);
        }
    }

    @Override // ek2.c0
    public void f() {
        k0.fillBlurBg$default(this, ((v0) business(v0.class)).f444185n, false, 2, null);
    }

    @Override // ck2.f, com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public int getLiveRole() {
        return 2;
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public int getRelativeLayoutId() {
        return R.layout.azk;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public ei0.v0 getTRTCLiveCore() {
        return null;
    }

    @Override // ek2.b0
    public Context getUIContext() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        return context;
    }

    public final d0 getUiClickListener() {
        return this.uiClickListener;
    }

    @Override // ek2.c0
    public void i(int i16) {
        hideLoadingLayer(false);
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            y1Var.x1(i16);
        }
        y1 y1Var2 = (y1) getPlugin(y1.class);
        if (y1Var2 != null) {
            y1Var2.v1();
        }
    }

    @Override // ek2.c0
    public void j(int i16) {
        s(i16);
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
    }

    @Override // ek2.c0
    public void l(int i16, int i17) {
        getShoppingReplayBaseUIC().h(i16, i17);
        u1 u1Var = (u1) getPlugin(u1.class);
        if (u1Var != null) {
            u1Var.s1();
        }
    }

    @Override // xi0.g
    public void onAcceptLiveMic(a info) {
        o.g(info, "info");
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
        o.g(incomingNumber, "incomingNumber");
    }

    @Override // xi0.g
    public void onCloseLiveMic(xi0.f info) {
        o.g(info, "info");
        if (x8.D0(((v0) business(v0.class)).k5(), info.f423951d)) {
            int i16 = info.f423952e;
            m2.j(getTAG(), "onCloseLinkMicSelf micType:" + i16, null);
            return;
        }
        int i17 = info.f423952e;
        m2.j(getTAG(), "onCloseLinkMicOthers micType:" + i17, null);
        if (((v0) business(v0.class)).C3() == 0 || ((v0) business(v0.class)).C3() != 1) {
            return;
        }
        List list = ((d4) business(d4.class)).f443714w;
        o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext() && !x8.D0(((p) it.next()).f422719a, ((v0) business(v0.class)).k5())) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onLiveEventCallback(int i16, Bundle bundle) {
    }

    public final void q(boolean z16) {
        u0 u0Var = k1.f424159r;
        u0Var.a().k(getSeiProcessViewCallbackProxy());
        k1.t(u0Var.a(), -1, null, null, null, false, 30, null);
        if (((j) business(j.class)).f212123i > 0) {
            ((dk2.d) business(dk2.d.class)).D3(((j) business(j.class)).f212123i);
            k1 k1VarA = u0Var.a();
            b liveMsgOffsetProcess = (b) ((n) new xj2.h(u0Var.a(), new ak2.f(3)).f424138c).getValue();
            o.g(liveMsgOffsetProcess, "liveMsgOffsetProcess");
            k1VarA.f424177p = liveMsgOffsetProcess;
        }
        getShoppingReplayBaseUIC().e(z16, false);
        getShoppingReplayDecorateUIC().e(z16, false);
    }

    public final void r() {
        getShoppingReplayBaseUIC().f();
        getShoppingReplayDecorateUIC().getClass();
        k1.f424159r.a().s(getSeiProcessViewCallbackProxy());
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void release() {
    }

    public final void s(int i16) {
        w wVar;
        u1 u1Var;
        a0 a0Var;
        y1 y1Var = (y1) getPlugin(y1.class);
        if (y1Var != null) {
            y1Var.u1();
        }
        if (i16 == 1 && (u1Var = (u1) getPlugin(u1.class)) != null && (a0Var = u1Var.f16795q) != null) {
            a0Var.f221889a.K();
        }
        w wVar2 = (w) getPlugin(w.class);
        if (!(wVar2 != null && wVar2.u0() == 0) || (wVar = (w) getPlugin(w.class)) == null) {
            return;
        }
        wVar.K0(8);
    }

    @Override // ek2.b0
    public void setUIClickListener(d0 listener) {
        o.g(listener, "listener");
        this.uiClickListener = listener;
    }

    public final void setUiClickListener(d0 d0Var) {
        this.uiClickListener = d0Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void unMount() {
        super.unMount();
    }

    @Override // ek2.b0
    public i y(Class modelClass) {
        o.g(modelClass, "modelClass");
        return super.getPlugin(modelClass);
    }
}
