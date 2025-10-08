package qu4;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class d implements su4.c {

    /* renamed from: a */
    public final /* synthetic */ dw3 f340412a;

    public d(dw3 dw3Var) {
        this.f340412a = dw3Var;
    }

    @Override // su4.c
    public void a(int i16, dw3 dw3Var) {
        e eVar = e.f340413a;
        StringBuilder sb6 = new StringBuilder("onResult: ");
        dw3 dw3Var2 = this.f340412a;
        sb6.append(dw3Var2.f397704d);
        sb6.append(", ");
        sb6.append(i16);
        m2.j("MicroMsg.LensInfoUserCache", sb6.toString(), null);
        v.V(new c(i16, dw3Var2, dw3Var));
    }
}
