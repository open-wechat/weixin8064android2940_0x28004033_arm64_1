package fk2;

import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f230660d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(a4 a4Var) {
        super(1);
        this.f230660d = a4Var;
    }

    @Override // di5.l
    public final Object invoke(Object value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (value instanceof JSONObject) {
            a4 a4Var = this.f230660d;
            a4Var.getClass();
            return zs4.b.e((JSONObject) value, new u3(a4Var));
        }
        if (!(value instanceof JSONArray)) {
            return value;
        }
        t3 t3Var = t3.f230641d;
        LinkedList linkedList = new LinkedList();
        je.e.b((JSONArray) value, new je.d(t3Var, linkedList));
        return linkedList;
    }
}
