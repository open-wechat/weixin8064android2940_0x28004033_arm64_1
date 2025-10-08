package ev0;

import com.tencent.mm.booter.w1;
import com.tencent.mm.plugin.zero.b1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import ph5.c0;
import wq4.b20;
import wq4.i50;
import wq4.nh5;

/* loaded from: classes7.dex */
public final class u implements a {

    /* renamed from: a, reason: collision with root package name */
    public final List f224140a;

    public u(List contactList) {
        kotlin.jvm.internal.o.g(contactList, "contactList");
        this.f224140a = contactList;
    }

    @Override // ev0.a
    public y a(t initController) {
        int i16;
        b20 b20Var;
        kotlin.jvm.internal.o.g(initController, "initController");
        b1 b1Var = new b1();
        b1Var.b("NetSceneInit");
        List list = this.f224140a;
        int i17 = 0;
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            b20 b20Var2 = new b20();
            b20Var2.f395256d = 2;
            nh5 nh5Var = new nh5();
            nh5Var.d(((i50) obj).f401341f.initialProtobufBytes());
            b20Var2.f395257e = nh5Var;
            try {
                i16 = 1;
                b20Var = b20Var2;
            } catch (Throwable th6) {
                th = th6;
                i16 = 1;
                b20Var = b20Var2;
            }
            try {
                b1Var.d("NetSceneInit", i17, list.size(), b20Var2, true, w1.e(), 1);
                initController.f224128o++;
            } catch (Throwable th7) {
                th = th7;
                m2.n("MicroMsg.NetSceneInit.dkInit", th, "InitTaskBatchContactRsp err", new Object[0]);
                dv0.l.f216365a.b(b20Var, th, i16);
                i17 = i18;
            }
            i17 = i18;
        }
        ((LinkedList) initController.f224131r).poll();
        b1Var.a("NetSceneInit");
        return y.f224151e;
    }

    @Override // ev0.a
    public String b() {
        return "InitTaskBatchContactRsp@" + hashCode();
    }
}
