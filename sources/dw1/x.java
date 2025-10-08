package dw1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import h21.b5;
import wq4.c06;

/* loaded from: classes7.dex */
public final class x implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f216846a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c06 f216847b;

    public x(a0 a0Var, c06 c06Var) {
        this.f216846a = a0Var;
        this.f216847b = c06Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        if (b5Var != null) {
            r1 r1Var = new r1(a3.f181960a);
            r1Var.g(this.f216846a.getActivity().getString(R.string.k0e, b5Var.field_nickname));
            r1Var.a(true);
            r1Var.m(R.string.f45976i4);
            r1Var.b(new w(b5Var, this.f216847b));
            r1Var.o();
        }
    }
}
