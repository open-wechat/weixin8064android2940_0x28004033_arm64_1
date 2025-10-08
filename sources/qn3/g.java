package qn3;

import android.view.View;
import tw4.f0;

/* loaded from: classes14.dex */
public final class g implements an3.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f338229a;

    public g(l lVar) {
        this.f338229a = lVar;
    }

    @Override // an3.p
    public void onClick(View view) {
        l lVar = this.f338229a;
        p pVar = lVar.f338245k;
        if (pVar == null) {
            return;
        }
        if ((lVar.f338238d instanceof f0) || lVar.f338240f != null) {
            w wVar = lVar.f338246l;
            kotlin.jvm.internal.o.d(pVar);
            wVar.c(pVar.k() / 2.0f, 0.0f);
        }
    }
}
