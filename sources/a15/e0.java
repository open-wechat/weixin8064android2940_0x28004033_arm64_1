package a15;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import vr.b2;

/* loaded from: classes6.dex */
public final class e0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a */
    public final /* synthetic */ a1 f607a;

    public e0(a1 a1Var) {
        this.f607a = a1Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        String str = a1.f577r;
        m2.j(str, "onEnterForeground", null);
        if (!a1.f578s) {
            m2.s(str, "onEnterForeground, register failed: SCREENSHOT_SHARE_ENABLED is false", null);
            return;
        }
        b2 b2Var = (b2) bv4.n0.c(b2.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((c0) b2Var).da(context, this.f607a, Boolean.TRUE);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        String str = a1.f577r;
        m2.j(str, "onExitForeground", null);
        if (!a1.f578s) {
            m2.s(str, "onExitForeground, unregister failed: SCREENSHOT_SHARE_ENABLED is false", null);
            return;
        }
        b2 b2Var = (b2) bv4.n0.c(b2.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((c0) b2Var).ga(context, this.f607a, Boolean.TRUE);
    }
}
