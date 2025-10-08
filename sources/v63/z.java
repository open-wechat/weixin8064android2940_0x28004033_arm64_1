package v63;

import aw0.t2;
import aw0.u2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class z implements i {

    /* renamed from: a */
    public final /* synthetic */ String f379442a;

    /* renamed from: b */
    public final /* synthetic */ t2 f379443b;

    public z(b0 b0Var, String str, t2 t2Var) {
        this.f379442a = str;
        this.f379443b = t2Var;
    }

    @Override // v63.i
    public boolean a() {
        String str = this.f379442a;
        m2.j("MicroMsg.MMSightVideoMsgSendCallback", "iUpdateVideoFile1 %s", str);
        int iQ = u2.q(str);
        t2 t2Var = this.f379443b;
        t2Var.f9969f = iQ;
        t2Var.U = 32;
        aw0.m2.ya().A(t2Var);
        return true;
    }
}
