package vf2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import s65.i1;

/* loaded from: classes3.dex */
public final class a0 implements i1 {

    /* renamed from: a */
    public final /* synthetic */ m0 f381314a;

    public a0(m0 m0Var) {
        this.f381314a = m0Var;
    }

    @Override // s65.i1
    public void a(View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("NearbyActionBarUIC", "onDoubleClick ...", null);
        ((t0) t0.f344539d).B(new z(this.f381314a));
    }
}
