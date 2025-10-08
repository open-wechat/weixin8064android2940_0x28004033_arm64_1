package u32;

import android.view.View;

/* loaded from: classes2.dex */
public final class d extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ v f369310a;

    /* renamed from: b */
    public final /* synthetic */ long f369311b;

    public d(v vVar, long j16) {
        this.f369310a = vVar;
        this.f369311b = j16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            this.f369310a.f369371e.g().e(this.f369311b);
        }
    }
}
