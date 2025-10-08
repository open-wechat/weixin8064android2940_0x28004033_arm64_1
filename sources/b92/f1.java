package b92;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class f1 extends c75.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f13278a;

    public f1(h1 h1Var) {
        this.f13278a = h1Var;
    }

    @Override // c75.v
    public void d(View view, long j16, long j17, boolean z16, long j18) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("KtvNoSingerWidget", "onViewExposed: " + z16, null);
        if (z16) {
            this.f13278a.f13286c.d(false);
        }
    }
}
