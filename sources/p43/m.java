package p43;

import com.tencent.mm.R;
import com.tencent.mm.plugin.media.image.SwitchableImageContainer;
import hl.x0;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f324373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f324373d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        x0 x0Var = this.f324373d.f324375p;
        if (x0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (x0Var.f263041b == null) {
            x0Var.f263041b = (SwitchableImageContainer) x0Var.f263040a.findViewById(R.id.tyx);
        }
        return x0Var.f263041b;
    }
}
