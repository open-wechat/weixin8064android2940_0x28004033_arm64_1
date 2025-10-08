package vi2;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.r71;
import wq4.u71;

/* loaded from: classes2.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u71 f382315e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(p2 p2Var, u71 u71Var) {
        super(2);
        this.f382314d = p2Var;
        this.f382315e = u71Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String string;
        r71 r71Var = (r71) obj;
        r71 r71Var2 = (r71) obj2;
        if (r71Var == null || (string = r71Var.getString(3)) == null) {
            string = "";
        }
        String string2 = r71Var2 != null ? r71Var2.getString(3) : null;
        String str = string2 != null ? string2 : "";
        p2 p2Var = this.f382314d;
        p2Var.f382347s = str;
        ArrayList arrayList = new ArrayList();
        if (r71Var2 != null) {
            LinkedList list = r71Var2.getList(4);
            kotlin.jvm.internal.o.f(list, "getLbs_response_list(...)");
            arrayList.addAll(list);
        }
        if (r71Var != null) {
            LinkedList list2 = r71Var.getList(4);
            kotlin.jvm.internal.o.f(list2, "getLbs_response_list(...)");
            arrayList.addAll(list2);
        }
        p2Var.M3(p2Var.I3(this.f382315e, string, arrayList));
        return oh5.f0.f319900a;
    }
}
