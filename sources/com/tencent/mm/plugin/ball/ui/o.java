package com.tencent.mm.plugin.ball.ui;

import android.view.MotionEvent;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.plugin.ball.service.r4;

/* loaded from: classes13.dex */
public class o implements wh1.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f87917a;

    public o(p pVar) {
        this.f87917a = pVar;
    }

    @Override // wh1.u
    public void a(MotionEvent motionEvent) {
        this.f87917a.f87924c = motionEvent.getRawX();
    }

    @Override // wh1.u
    public void c(int i16, int i17) {
    }

    @Override // wh1.u
    public boolean d(MotionEvent motionEvent) {
        return false;
    }

    @Override // wh1.u
    public int e() {
        return 0;
    }

    @Override // wh1.u
    public boolean enableSwipeBack() {
        return false;
    }

    @Override // wh1.u
    public void f(float f16) {
        fi1.h hVar = this.f87917a.f87923b;
        if (f16 >= 0.1f) {
            float f17 = f16 * 2.0f;
            f = f17 >= 0.0f ? f17 : 0.0f;
            if (f > 1.0f) {
                f = 1.0f;
            }
        }
        m4 m4Var = ((r4) hVar).f87800a;
        zh1.x xVar = m4Var.f87724h;
        if (xVar != null) {
            xVar.l(m4Var.f87720d, f);
        }
    }

    @Override // wh1.u
    public boolean g() {
        return false;
    }

    @Override // wh1.u
    public int h(boolean z16) {
        p pVar = this.f87917a;
        if (!z16) {
            m4 m4Var = ((r4) pVar.f87923b).f87800a;
            zh1.x xVar = m4Var.f87724h;
            if (xVar != null) {
                xVar.l(m4Var.f87720d, 0.0f);
            }
            return 1;
        }
        m4 m4Var2 = ((r4) pVar.f87923b).f87800a;
        zh1.x xVar2 = m4Var2.f87724h;
        if (xVar2 != null) {
            xVar2.l(m4Var2.f87720d, 1.0f);
        }
        ((r4) pVar.f87923b).a(pVar.f87924c);
        return 1;
    }
}
