package pg2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import s65.i1;

/* loaded from: classes9.dex */
public final class p implements i1 {

    /* renamed from: a */
    public final /* synthetic */ y f327060a;

    public p(y yVar) {
        this.f327060a = yVar;
    }

    @Override // s65.i1
    public void a(View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("NearbyLiveSquareTabLayoutUIC", "onDoubleClick ...", null);
        ((t0) t0.f344539d).B(new o(this.f327060a));
    }
}
