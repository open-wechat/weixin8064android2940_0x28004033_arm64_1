package cc2;

import java.util.List;
import wq4.zz1;
import y62.ta;

/* loaded from: classes.dex */
public final class w6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p8 f22754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(p8 p8Var) {
        super(1);
        this.f22754d = p8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p8 p8Var = this.f22754d;
        p8Var.d((List) obj);
        ta taVar = (ta) p8Var.e(ta.class);
        if (taVar != null) {
            taVar.T3(zz1.kActionType_ShareLive);
        }
        return oh5.f0.f319900a;
    }
}
