package nc1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import tw4.g4;
import tw4.o4;
import wq4.mb;

/* loaded from: classes8.dex */
public class o0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f309859d;

    public o0(q0 q0Var) {
        this.f309859d = q0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        q0 q0Var = this.f309859d;
        m2.j("MicroMsg.AppBrandIDCardVerifyPwdFrag", "phone_list.size %d", Integer.valueOf(q0Var.f309867d.f84325e.f405549f.size()));
        Iterator it = q0Var.f309867d.f84325e.f405549f.iterator();
        while (it.hasNext()) {
            mb mbVar = (mb) it.next();
            if (x8.K0(mbVar.f404823d) || x8.K0(mbVar.f404824e)) {
                m2.e("MicroMsg.AppBrandIDCardVerifyPwdFrag", "phone_id or show_phone is empty, continue", null);
            } else {
                g4Var.f(q0Var.f309867d.f84325e.f405549f.indexOf(mbVar), mbVar.f404824e);
            }
        }
    }
}
