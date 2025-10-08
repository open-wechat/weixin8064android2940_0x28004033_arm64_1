package vi2;

import java.util.LinkedList;
import wq4.o11;
import wq4.u71;

/* loaded from: classes2.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u71 f382326e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p2 p2Var, u71 u71Var) {
        super(1);
        this.f382325d = p2Var;
        this.f382326e = u71Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        o11 o11Var;
        o11 o11Var2;
        o11 o11Var3;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null || (o11Var3 = (o11) fVar.f66523d) == null || (string = o11Var3.getString(6)) == null) {
            string = "";
        }
        LinkedList list = null;
        String string2 = (fVar == null || (o11Var2 = (o11) fVar.f66523d) == null) ? null : o11Var2.getString(7);
        String str = string2 != null ? string2 : "";
        p2 p2Var = this.f382325d;
        p2Var.f382347s = str;
        if (fVar != null && (o11Var = (o11) fVar.f66523d) != null) {
            list = o11Var.getList(3);
        }
        p2Var.M3(p2Var.I3(this.f382326e, string, list));
        return oh5.f0.f319900a;
    }
}
