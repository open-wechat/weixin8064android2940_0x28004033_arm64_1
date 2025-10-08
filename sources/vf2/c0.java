package vf2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import s65.d1;

/* loaded from: classes3.dex */
public final class c0 implements d1 {

    /* renamed from: a */
    public final /* synthetic */ m0 f381317a;

    public c0(m0 m0Var) {
        this.f381317a = m0Var;
    }

    @Override // s65.d1
    public void a(View view, MotionEvent e16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
        m2.j("NearbyActionBarUIC", "onDoubleClick ...", null);
        ((t0) t0.f344539d).B(new b0(this.f381317a));
    }
}
