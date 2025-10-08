package lo;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import nt0.d1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class a extends c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f298862d;

    public a(d3 d3Var) {
        this.f298862d = d3Var;
    }

    @Override // nt0.d1
    public void a(int i16, int i17, String str, d1 d1Var) {
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(this.f298862d.h1());
        if (p3VarP == null || !"@blacklist".equals(p3VarP.Z0())) {
            return;
        }
        ((u1) ((i3) j1.s(i3.class))).ga().R(new String[]{p3VarP.l1()}, "");
    }
}
