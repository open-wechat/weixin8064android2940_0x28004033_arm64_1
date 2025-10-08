package y62;

import java.util.LinkedList;
import wq4.b25;
import wq4.kn1;
import wq4.kz3;
import wq4.z00;

/* loaded from: classes.dex */
public final class bs extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ cs f430331b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(cs csVar, Class cls) {
        super(cls);
        this.f430331b = csVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        kz3 kz3Var;
        kn1 result = (kn1) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        LinkedList<b25> list = result.getList(0);
        if (list != null) {
            for (b25 b25Var : list) {
                if (b25Var.getLong(0) == 1) {
                    z00 z00Var = (z00) b25Var.getCustom(4);
                    if (z00Var != null && z00Var.getLong(0) == 1) {
                        z00 z00Var2 = (z00) b25Var.getCustom(4);
                        boolean z16 = (z00Var2 == null || (kz3Var = (kz3) z00Var2.getCustom(1)) == null || kz3Var.getLong(0) != 1) ? false : true;
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSharePromptTipsController", "#startPolling wording=" + b25Var.getString(1) + " duration=" + b25Var.getInteger(3) + ", needRedDot=" + z16, null);
                        ah0.v.V(new as(this.f430331b, z16, b25Var));
                    }
                }
            }
        }
    }
}
