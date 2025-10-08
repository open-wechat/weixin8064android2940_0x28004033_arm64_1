package th1;

import com.tencent.mm.ui.widget.dialog.m2;

/* loaded from: classes7.dex */
public final class v0 extends m2 {

    /* renamed from: d */
    public final /* synthetic */ w0 f364546d;

    /* renamed from: e */
    public final /* synthetic */ ft4.f f364547e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(w0 w0Var, ft4.f fVar) {
        super(null, 0);
        this.f364546d = w0Var;
        this.f364547e = fVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public int a() {
        return this.f364546d.f364552d.size();
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public CharSequence c(int i16) {
        return (CharSequence) ((oh5.l) this.f364546d.f364552d.get(i16)).f319907d;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public boolean d(int i16) {
        d dVar = new d(e.f364445f, null);
        ft4.f fVar = this.f364547e;
        fVar.v(dVar);
        fVar.v(new e2((o0) ((oh5.l) this.f364546d.f364552d.get(i16)).f319908e, null, 2, null));
        super.d(i16);
        return true;
    }
}
