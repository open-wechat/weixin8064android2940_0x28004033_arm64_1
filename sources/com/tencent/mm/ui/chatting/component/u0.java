package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.view.FrameMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ChatFrameJankReportStruct;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class u0 extends a implements ym.e, y4.g {

    /* renamed from: m */
    public static final HashMap f188164m;

    /* renamed from: n */
    public static final ArrayList f188165n;

    /* renamed from: e */
    public boolean f188166e;

    /* renamed from: g */
    public y4.i f188168g;

    /* renamed from: f */
    public boolean f188167f = true;

    /* renamed from: h */
    public final long f188169h = hi5.e.f262034d.g(Database.DictDefaultMatchValue);

    /* renamed from: i */
    public final int f188170i = ix4.u.f275027r.a();

    static {
        new t0(null);
        f188164m = new HashMap();
        f188165n = new ArrayList();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        boolean z16 = ny4.b.f315500a;
        if (ny4.b.f315500a) {
            if (this.f188167f) {
                Object objO = this.f186947d.o();
                View view = objO instanceof View ? (View) objO : null;
                if (view != null) {
                    ViewParent parent = view.getParent();
                    while (parent instanceof View) {
                        view = parent;
                        parent = view.getParent();
                    }
                    Object tag = view.getTag(R.id.jid);
                    if (tag == null) {
                        tag = new y4.s();
                        view.setTag(R.id.jid, tag);
                    }
                    Window window = this.f186947d.g().getWindow();
                    kotlin.jvm.internal.o.f(window, "getWindow(...)");
                    kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                    this.f188168g = new y4.i(window, kotlinx.coroutines.g2.a(kotlinx.coroutines.internal.b0.f293133a), this, null);
                }
                this.f188167f = false;
            }
            y4.i iVar = this.f188168g;
            if (iVar == null) {
                return;
            }
            iVar.a(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        f188165n.clear();
        f188164m.clear();
        y4.i iVar = this.f188168g;
        if (iVar == null) {
            return;
        }
        iVar.a(false);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
    }

    @Override // y4.g
    public void L3(y4.d frameData) {
        kotlin.jvm.internal.o.g(frameData, "frameData");
        if (frameData.f429419c) {
            ChatFrameJankReportStruct chatFrameJankReportStruct = new ChatFrameJankReportStruct();
            chatFrameJankReportStruct.f52885d = chatFrameJankReportStruct.b("SessionId", this.f186947d.v(), true);
            chatFrameJankReportStruct.f52887f = frameData.f429418b;
            chatFrameJankReportStruct.f52896o = chatFrameJankReportStruct.b("StringVal2", "true", true);
            if (frameData instanceof y4.e) {
                Activity activityG = this.f186947d.g();
                kotlin.jvm.internal.o.f(activityG, "getContext(...)");
                if (v0.f188226a == 0) {
                    Window window = activityG.getWindow();
                    float f16 = 60.0f;
                    float refreshRate = window != null ? window.getWindowManager().getDefaultDisplay().getRefreshRate() : 60.0f;
                    if (refreshRate >= 30.0f && refreshRate <= 200.0f) {
                        f16 = refreshRate;
                    }
                    v0.f188226a = (int) f16;
                }
                chatFrameJankReportStruct.f52892k = v0.f188226a;
                y4.e eVar = (y4.e) frameData;
                FrameMetrics frameMetrics = eVar.f429422f;
                long metric = frameMetrics != null ? frameMetrics.getMetric(0) : -1L;
                FrameMetrics frameMetrics2 = eVar.f429422f;
                long metric2 = frameMetrics2 != null ? frameMetrics2.getMetric(1) : -1L;
                FrameMetrics frameMetrics3 = eVar.f429422f;
                long metric3 = frameMetrics3 != null ? frameMetrics3.getMetric(2) : -1L;
                FrameMetrics frameMetrics4 = eVar.f429422f;
                long metric4 = frameMetrics4 != null ? frameMetrics4.getMetric(3) : -1L;
                FrameMetrics frameMetrics5 = eVar.f429422f;
                long metric5 = frameMetrics5 != null ? frameMetrics5.getMetric(4) : -1L;
                FrameMetrics frameMetrics6 = eVar.f429422f;
                long metric6 = frameMetrics6 != null ? frameMetrics6.getMetric(5) : -1L;
                FrameMetrics frameMetrics7 = eVar.f429422f;
                long metric7 = frameMetrics7 != null ? frameMetrics7.getMetric(6) : -1L;
                FrameMetrics frameMetrics8 = eVar.f429422f;
                long metric8 = frameMetrics8 != null ? frameMetrics8.getMetric(7) : -1L;
                chatFrameJankReportStruct.f52894m = this.f188166e ? 1L : 0L;
                chatFrameJankReportStruct.f52886e = metric;
                chatFrameJankReportStruct.f52888g = metric2;
                chatFrameJankReportStruct.f52897p = metric3;
                chatFrameJankReportStruct.f52898q = metric4;
                chatFrameJankReportStruct.f52899r = metric5;
                chatFrameJankReportStruct.f52900s = metric6;
                chatFrameJankReportStruct.f52901t = metric7;
                chatFrameJankReportStruct.f52902u = metric8;
                if (metric5 != 0) {
                    String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((metric4 * 1.0f) / metric5)}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    chatFrameJankReportStruct.f52895n = chatFrameJankReportStruct.b("StringVal1", wk5.i0.r(str, ",", ";", false), true);
                }
            }
            if (frameData instanceof y4.f) {
                chatFrameJankReportStruct.f52889h = ((y4.f) frameData).f429423g;
            }
            chatFrameJankReportStruct.f52890i = vi.d.e(com.tencent.mm.sdk.platformtools.a3.f181960a).f381907d;
            chatFrameJankReportStruct.f52891j = this.f188170i;
            chatFrameJankReportStruct.f52893l = this.f188169h;
            chatFrameJankReportStruct.k();
        }
        f188165n.clear();
        f188164m.clear();
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (i16 == 0) {
            this.f188166e = false;
        } else if (i16 == 1 || i16 == 2) {
            this.f188166e = true;
        }
    }
}
