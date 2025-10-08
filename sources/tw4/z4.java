package tw4;

import com.tencent.mm.ui.base.MMOverScrollView;

/* loaded from: classes4.dex */
public final class z4 implements x4 {

    /* renamed from: a, reason: collision with root package name */
    public final y4 f367885a;

    public z4(y4 provider) {
        kotlin.jvm.internal.o.g(provider, "provider");
        this.f367885a = provider;
    }

    @Override // tw4.x4
    public boolean a() {
        return true;
    }

    @Override // tw4.x4
    public boolean d(boolean z16, boolean z17) {
        if (!z17) {
            return false;
        }
        if (z16) {
            return true;
        }
        y4 y4Var = this.f367885a;
        ((b5) y4Var).e(-((b5) y4Var).c(), 150);
        return true;
    }

    @Override // tw4.x4
    public boolean e(float f16) {
        y4 y4Var = this.f367885a;
        if (f16 < -4000.0f) {
            b5 b5Var = (b5) y4Var;
            MMOverScrollView mMOverScrollView = b5Var.f367582a;
            mMOverScrollView.f185908p = true;
            mMOverScrollView.f185902g.fling(0, b5Var.c(), 0, -((int) f16), 0, 0, 0, 1);
            mMOverScrollView.f185909q = true;
            mMOverScrollView.postInvalidate();
        } else {
            y4.b(y4Var, -((b5) y4Var).c(), 0, 2, null);
        }
        return true;
    }

    @Override // tw4.x4
    public boolean f(float f16) {
        int i16 = (int) f16;
        y4 y4Var = this.f367885a;
        int iC = ((b5) y4Var).c() + i16;
        if (((b5) y4Var).f367582a.f185911s) {
            if (iC <= 0) {
                ((b5) y4Var).d(i16 / 2);
                return true;
            }
            if (((b5) y4Var).c() >= 0) {
                return false;
            }
            ((b5) y4Var).d(-((b5) y4Var).c());
            return true;
        }
        if (!((b5) y4Var).f367582a.f185912t) {
            return false;
        }
        if (iC >= 0) {
            ((b5) y4Var).d(i16 / 2);
            return true;
        }
        if (((b5) y4Var).c() <= 0) {
            return false;
        }
        ((b5) y4Var).d(-((b5) y4Var).c());
        return true;
    }
}
