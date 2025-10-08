package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.b5;
import tw4.x4;
import tw4.y4;

/* loaded from: classes4.dex */
public final class o implements x4 {

    /* renamed from: a */
    public final y4 f161367a;

    /* renamed from: b */
    public int f161368b;

    /* renamed from: c */
    public di5.l f161369c;

    public o(y4 provider) {
        kotlin.jvm.internal.o.g(provider, "provider");
        this.f161367a = provider;
        this.f161368b = 800;
    }

    @Override // tw4.x4
    public boolean a() {
        SnsMethodCalculate.markStartTimeMs(w71.o.NAME, "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        SnsMethodCalculate.markEndTimeMs(w71.o.NAME, "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        return true;
    }

    @Override // tw4.x4
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
    }

    @Override // tw4.x4
    public boolean d(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        if (!z17) {
            SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
            return false;
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
            return true;
        }
        y4 y4Var = this.f161367a;
        int iC = ((b5) y4Var).c();
        int i16 = this.f161368b;
        if (iC < (-i16) / 2) {
            y4.b(y4Var, (-i16) - ((b5) y4Var).c(), 0, 2, null);
            di5.l lVar = this.f161369c;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } else {
            y4.b(y4Var, -((b5) y4Var).c(), 0, 2, null);
            di5.l lVar2 = this.f161369c;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
        }
        SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        return true;
    }

    @Override // tw4.x4
    public boolean e(float f16) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        y4 y4Var = this.f161367a;
        ((b5) y4Var).f367582a.f185902g.fling(0, ((b5) y4Var).c(), 0, -((int) f16), 0, 0, -this.f161368b, 0);
        int finalY = ((b5) y4Var).f367582a.f185902g.getFinalY();
        int i16 = this.f161368b;
        if (finalY < (-i16) / 2) {
            y4.b(y4Var, (-i16) - ((b5) y4Var).c(), 0, 2, null);
            di5.l lVar = this.f161369c;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } else {
            y4.b(y4Var, -((b5) y4Var).c(), 0, 2, null);
            di5.l lVar2 = this.f161369c;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        return true;
    }

    @Override // tw4.x4
    public boolean f(float f16) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        int i16 = (int) (f16 / 2);
        b5 b5Var = (b5) this.f161367a;
        int iC = b5Var.c() + i16;
        b5Var.c();
        if (iC <= 0 && iC >= (-this.f161368b)) {
            b5Var.d(i16);
            SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
            return true;
        }
        if (b5Var.c() >= 0) {
            SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
            return false;
        }
        int i17 = -this.f161368b;
        if (iC < i17) {
            b5Var.f367582a.scrollTo(0, i17);
        } else {
            b5Var.d(Math.min(i16, -b5Var.c()));
        }
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
        return true;
    }
}
