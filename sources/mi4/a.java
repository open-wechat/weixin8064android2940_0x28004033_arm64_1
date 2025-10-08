package mi4;

import ci4.p;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import ji4.o0;
import ki4.c0;
import li4.i;
import li4.q;
import oh5.n;
import y45.u1;

/* loaded from: classes9.dex */
public final class a implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f305557a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f305558b;

    public a(b bVar, q qVar) {
        this.f305557a = bVar;
        this.f305558b = qVar;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        b bVar = this.f305557a;
        c0 c0Var = bVar.f305561d;
        c0Var.f290356a.f229610b.c(c0Var.a(hi4.f.f262025f));
        c0 c0Var2 = bVar.f305561d;
        c0Var2.e(z16);
        bVar.c((MMSwitchBtn) ((n) this.f305558b.f298320f).getValue(), c0Var2.f290358c);
        i iVar = (i) bVar.f305560c;
        li4.d dVar = (li4.d) iVar.f298310a.get();
        iVar.f298311b = dVar != null ? ((o0) dVar).e() : null;
        ci4.i iVar2 = iVar.f298312c;
        if (iVar2 != null) {
            ((p) iVar2).w(false);
        }
        ci4.i iVar3 = iVar.f298312c;
        if (iVar3 != null) {
            ((p) iVar3).w(false);
        }
    }
}
