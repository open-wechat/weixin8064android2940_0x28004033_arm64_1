package ev0;

import com.tencent.mm.booter.w1;
import com.tencent.mm.plugin.zero.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.b20;
import wq4.wi4;
import yy0.j1;

/* loaded from: classes7.dex */
public final class x implements a {

    /* renamed from: a, reason: collision with root package name */
    public final wi4 f224148a;

    /* renamed from: b, reason: collision with root package name */
    public int f224149b;

    public x(int i16, int i17, String str, wi4 wi4Var, int i18, int i19, kotlin.jvm.internal.i iVar) {
        wi4Var = (i19 & 8) != 0 ? null : wi4Var;
        i18 = (i19 & 16) != 0 ? 0 : i18;
        this.f224148a = wi4Var;
        this.f224149b = i18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ev0.a
    public y a(t initController) {
        LinkedList linkedList;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(initController, "initController");
        b1 b1Var = new b1();
        b1Var.b("NetSceneInit");
        int i16 = ((Boolean) ((oh5.n) initController.f224132s).getValue()).booleanValue() ? Integer.MAX_VALUE : initController.f224123g ? 40 : 10;
        int i17 = 0;
        while (true) {
            if (i17 >= i16) {
                break;
            }
            wi4 wi4Var = this.f224148a;
            b20Var = null;
            b20Var = null;
            b20 b20Var = null;
            if (((wi4Var != null ? wi4Var.f413453i : null) != null && this.f224149b < wi4Var.f413453i.size()) == true) {
                if (((wi4Var != null ? wi4Var.f413453i : null) != null && this.f224149b < wi4Var.f413453i.size()) != false && wi4Var != null && (linkedList2 = wi4Var.f413453i) != null) {
                    b20Var = (b20) linkedList2.get(this.f224149b);
                }
                b1Var.d("NetSceneInit", this.f224149b, (wi4Var == null || (linkedList = wi4Var.f413453i) == null) ? 0 : linkedList.size(), b20Var, true, w1.e(), 1);
                this.f224149b++;
                initController.f224128o++;
                i17++;
            } else {
                ((LinkedList) initController.f224131r).poll();
                String strL = x8.l(j1.d(wi4Var != null ? wi4Var.f413448d : null));
                String strL2 = x8.l(j1.d(wi4Var != null ? wi4Var.f413449e : null));
                rg0.j1.u().d().w(8197, strL);
                rg0.j1.u().d().w(8198, strL2);
                rg0.j1.u().d().w(16, 0);
                Object[] objArr = new Object[3];
                objArr[0] = wi4Var != null ? Integer.valueOf(wi4Var.f413450f) : null;
                objArr[1] = strL;
                objArr[2] = strL2;
                m2.j("MicroMsg.NetSceneInit.dkInit", "ContinueFlag:%s, cur[%s], max[%s]", objArr);
                rg0.j1.u().d().w(8196, wi4Var != null ? Long.valueOf(wi4Var.f413450f) : null);
                rg0.j1.u().d().i(true);
            }
        }
        b1Var.a("NetSceneInit");
        return y.f224151e;
    }

    @Override // ev0.a
    public String b() {
        return "InitTaskNewInitRsp@" + hashCode();
    }
}
