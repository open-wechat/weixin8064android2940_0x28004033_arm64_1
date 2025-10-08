package ep1;

import android.widget.ImageView;
import android.widget.TextView;
import wq4.f96;

/* loaded from: classes9.dex */
public abstract class z2 implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public TextView f222934d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f222935e;

    public z2() {
        a();
    }

    public abstract void a();

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        ImageView imageView = this.f222935e;
        if (imageView == null) {
            return true;
        }
        if (z16) {
            imageView.setVisibility(0);
            return true;
        }
        imageView.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        TextView textView = this.f222934d;
        if (textView == null) {
            return true;
        }
        if (z16) {
            textView.setVisibility(0);
            return true;
        }
        textView.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
