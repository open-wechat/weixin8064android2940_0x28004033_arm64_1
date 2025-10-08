package xj2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.LinkedList;
import java.util.List;
import zd2.t4;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f424238d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar) {
        super(0);
        this.f424238d = yVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        LinkedList linkedList = new LinkedList();
        y yVar = this.f424238d;
        if (((dk2.j) yVar.c(dk2.j.class)).G3() && zd2.g0.D3((zd2.g0) yVar.c(zd2.g0.class), null, 1, null)) {
            linkedList.add(new oh5.l(1, null));
        }
        String str = (String) new v(yVar).invoke();
        if (str.length() > 0) {
            linkedList.add(new oh5.l(2, str));
        }
        sg sgVar = yVar.f424254i;
        if (sgVar != null) {
            sgVar.K0(0);
        }
        sg sgVar2 = yVar.f424254i;
        if (sgVar2 != null) {
            sgVar2.z1(linkedList, false, true);
        }
        vf vfVar = yVar.f424256k;
        if (vfVar != null) {
            List list = ((t4) yVar.c(t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            vf.P1(vfVar, list, false, false, null, 14, null);
        }
        return oh5.f0.f319900a;
    }
}
