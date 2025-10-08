package androidx.appcompat.widget;

import android.view.View;

/* loaded from: classes12.dex */
public class l extends f1 {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ m f5496p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, View view, q qVar) {
        super(view);
        this.f5496p = mVar;
    }

    @Override // androidx.appcompat.widget.f1
    public l0.k0 b() {
        n nVar = this.f5496p.f5504f.A;
        if (nVar == null) {
            return null;
        }
        return nVar.a();
    }

    @Override // androidx.appcompat.widget.f1
    public boolean c() {
        this.f5496p.f5504f.o();
        return true;
    }

    @Override // androidx.appcompat.widget.f1
    public boolean d() {
        q qVar = this.f5496p.f5504f;
        if (qVar.C != null) {
            return false;
        }
        qVar.l();
        return true;
    }
}
