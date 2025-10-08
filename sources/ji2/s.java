package ji2;

import com.tencent.mm.modelbase.h1;
import com.tencent.mm.modelbase.m0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import ph5.n0;
import wq4.xc2;
import wq4.xn;

/* loaded from: classes2.dex */
public final class s implements h1 {
    @Override // com.tencent.mm.modelbase.n0
    public void b(xn businessInfo) {
        kotlin.jvm.internal.o.g(businessInfo, "businessInfo");
        xc2 xc2Var = new xc2();
        xc2Var.parseFrom(businessInfo.f414489e.g());
        q.f280231h.a().c(xc2Var, false, 0L);
        StringBuilder sb6 = new StringBuilder("newNpsSurveyTaskConf taskId = ");
        sb6.append(xc2Var.getLong(0));
        sb6.append(" positions = ");
        LinkedList list = xc2Var.getList(2);
        kotlin.jvm.internal.o.f(list, "getFeed_pos(...)");
        sb6.append(n0.e0(list, null, null, null, 0, null, null, 63, null));
        sb6.append(" conditions = ");
        sb6.append(xc2Var.getInteger(1));
        sb6.append(" deliver_scenes = ");
        sb6.append(xc2Var.getInteger(3));
        sb6.append(" startTime = ");
        sb6.append(xc2Var.getLong(4));
        sb6.append(" expireTime = ");
        sb6.append(xc2Var.getLong(5));
        sb6.append(" excludeDays = ");
        sb6.append(xc2Var.getInteger(6));
        m2.j("Finder.NpsSurveyFuncMsgExtension", sb6.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.n0
    public void f(int i16, m0 m0Var) {
    }
}
