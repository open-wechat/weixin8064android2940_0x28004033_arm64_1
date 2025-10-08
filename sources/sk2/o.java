package sk2;

import android.view.View;
import s65.n0;

/* loaded from: classes2.dex */
public final class o extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f356996a;

    public o(u uVar) {
        this.f356996a = uVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            return;
        }
        u uVar = this.f356996a;
        de5.c cVar = uVar.f357013r;
        if (cVar != null) {
            cVar.cancel(false);
        }
        uVar.f357013r = null;
    }
}
