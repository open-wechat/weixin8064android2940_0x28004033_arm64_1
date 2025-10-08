package pg2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import s65.d1;

/* loaded from: classes9.dex */
public final class r implements d1 {

    /* renamed from: a */
    public final /* synthetic */ y f327062a;

    public r(y yVar) {
        this.f327062a = yVar;
    }

    @Override // s65.d1
    public void a(View view, MotionEvent e16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
        m2.j("NearbyLiveSquareTabLayoutUIC", "onDoubleClick ...", null);
        ((t0) t0.f344539d).B(new q(this.f327062a));
    }
}
