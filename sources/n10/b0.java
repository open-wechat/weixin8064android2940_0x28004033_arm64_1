package n10;

import android.view.KeyEvent;

/* loaded from: classes3.dex */
public final class b0 implements d55.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f308103a;

    public b0(i0 i0Var) {
        this.f308103a = i0Var;
    }

    @Override // d55.e
    public final boolean a(d55.g gVar, int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return false;
        }
        ft4.f fVarD3 = this.f308103a.D3();
        if (fVarD3 != null) {
            fVarD3.v(new f15.c());
        }
        return true;
    }
}
