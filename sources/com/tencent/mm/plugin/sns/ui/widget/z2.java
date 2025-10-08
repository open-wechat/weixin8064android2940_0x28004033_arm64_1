package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.b5;
import tw4.x4;
import tw4.y4;
import tw4.z4;

/* loaded from: classes4.dex */
public final class z2 implements x4 {

    /* renamed from: a, reason: collision with root package name */
    public final y4 f161454a;

    /* renamed from: b, reason: collision with root package name */
    public final String f161455b;

    /* renamed from: c, reason: collision with root package name */
    public int f161456c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f161457d;

    /* renamed from: e, reason: collision with root package name */
    public int f161458e;

    /* renamed from: f, reason: collision with root package name */
    public v2 f161459f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f161460g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f161461h;

    /* renamed from: i, reason: collision with root package name */
    public final o f161462i;

    /* renamed from: j, reason: collision with root package name */
    public final z4 f161463j;

    /* renamed from: k, reason: collision with root package name */
    public x4 f161464k;

    public z2(y4 provider) {
        kotlin.jvm.internal.o.g(provider, "provider");
        this.f161454a = provider;
        this.f161455b = "MicroMsg.SnsOpenScroller";
        this.f161456c = 800;
        o oVar = new o(provider);
        this.f161462i = oVar;
        this.f161463j = new z4(provider);
        this.f161464k = oVar;
        y2 y2Var = new y2(this);
        SnsMethodCalculate.markStartTimeMs("setOnOpenChanged", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        oVar.f161369c = y2Var;
        SnsMethodCalculate.markEndTimeMs("setOnOpenChanged", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
    }

    @Override // tw4.x4
    public boolean a() {
        SnsMethodCalculate.markStartTimeMs(w71.o.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        com.tencent.mm.sdk.platformtools.m2.j(this.f161455b, "onTouchStart: " + this.f161457d + ", " + k() + ", " + this.f161461h + ", " + this.f161464k, null);
        if ((this.f161457d || k()) && ((b5) this.f161454a).f367582a.f185911s) {
            this.f161460g = false;
            this.f161464k = this.f161462i;
        } else {
            this.f161460g = true;
            this.f161464k = this.f161463j;
        }
        v2 v2Var = this.f161459f;
        if (v2Var != null) {
            v2Var.a();
        }
        boolean zA = this.f161464k.a();
        SnsMethodCalculate.markEndTimeMs(w71.o.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        return zA;
    }

    @Override // tw4.x4
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onScrollEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        v2 v2Var = this.f161459f;
        if (v2Var != null) {
            v2Var.e(this.f161460g);
        }
        g(true);
        SnsMethodCalculate.markEndTimeMs("onScrollEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
    }

    @Override // tw4.x4
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        v2 v2Var = this.f161459f;
        if (v2Var != null) {
            v2Var.b(this.f161460g, i16, ((b5) this.f161454a).c());
        }
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
    }

    @Override // tw4.x4
    public boolean d(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        boolean zD = this.f161464k.d(z16, z17);
        if (!zD) {
            SnsMethodCalculate.markStartTimeMs("getStateSettle", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            int i16 = this.f161458e;
            boolean z18 = i16 == 1 || i16 == 0;
            SnsMethodCalculate.markEndTimeMs("getStateSettle", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            if (!z18) {
                SnsMethodCalculate.markStartTimeMs("close$default", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
                i(true);
                SnsMethodCalculate.markEndTimeMs("close$default", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            }
        }
        this.f161461h = false;
        if (zD) {
            SnsMethodCalculate.markStartTimeMs("checkState$default", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            g(false);
            SnsMethodCalculate.markEndTimeMs("checkState$default", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        }
        v2 v2Var = this.f161459f;
        if (v2Var != null) {
            v2Var.d(this.f161460g);
        }
        SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        return zD;
    }

    @Override // tw4.x4
    public boolean e(float f16) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        boolean zE = this.f161464k.e(f16);
        this.f161461h = false;
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        return zE;
    }

    @Override // tw4.x4
    public boolean f(float f16) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        v2 v2Var = this.f161459f;
        if (v2Var != null) {
            v2Var.b(this.f161460g, (int) f16, ((b5) this.f161454a).c());
        }
        boolean zF = this.f161464k.f(f16);
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        return zF;
    }

    public final void g(boolean z16) {
        v2 v2Var;
        SnsMethodCalculate.markStartTimeMs("checkState", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        com.tencent.mm.sdk.platformtools.m2.j(this.f161455b, "checkState: " + z16, null);
        y4 y4Var = this.f161454a;
        int i16 = (((b5) y4Var).f367582a.f185902g.isFinished() ? ((b5) y4Var).c() : ((b5) y4Var).f367582a.f185902g.getFinalY()) < 0 ? z16 ? 1 : 2 : z16 ? 0 : 3;
        int i17 = this.f161458e;
        if (i17 != i16) {
            if (i16 == 0 && i17 != 3) {
                v2 v2Var2 = this.f161459f;
                if (v2Var2 != null) {
                    v2Var2.c(3, false);
                }
            } else if (i16 == 1 && i17 != 2 && (v2Var = this.f161459f) != null) {
                v2Var.c(2, false);
            }
            this.f161458e = i16;
            v2 v2Var3 = this.f161459f;
            if (v2Var3 != null) {
                v2Var3.c(i16, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkState", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
    }

    public final void h() {
        SnsMethodCalculate.markStartTimeMs("close", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        SnsMethodCalculate.markStartTimeMs("close$default", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        i(true);
        SnsMethodCalculate.markEndTimeMs("close$default", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        SnsMethodCalculate.markEndTimeMs("close", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
    }

    public final void i(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("close", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        this.f161460g = false;
        y4 y4Var = this.f161454a;
        if (z16) {
            y4.a(y4Var, 0, 0, 2, null);
            g(false);
        } else {
            ((b5) y4Var).f367582a.scrollTo(0, 0);
            g(true);
        }
        this.f161461h = false;
        SnsMethodCalculate.markEndTimeMs("close", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
    }

    public final int j() {
        SnsMethodCalculate.markStartTimeMs("getOpenState", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        int i16 = this.f161458e;
        SnsMethodCalculate.markEndTimeMs("getOpenState", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        return i16;
    }

    public final boolean k() {
        SnsMethodCalculate.markStartTimeMs("isOpen", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        boolean z16 = ((b5) this.f161454a).c() == (-this.f161456c) || this.f161461h;
        SnsMethodCalculate.markEndTimeMs("isOpen", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        return z16;
    }
}
