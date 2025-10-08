package r74;

import android.util.ArrayMap;
import gf5.uc0;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f342969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f342970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(JSONObject jSONObject, String str) {
        super(1);
        this.f342969d = jSONObject;
        this.f342970e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        uc0 context = (uc0) obj;
        kotlin.jvm.internal.o.g(context, "context");
        uc0 uc0Var = new uc0();
        uc0Var.parseFrom(context.getData());
        String string = this.f342969d.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        uc0Var.F1 = i0.s(string, ',', ';', false, 4, null);
        Boolean bool = Boolean.TRUE;
        ArrayMap arrayMap = uc0Var.Z1;
        arrayMap.put(807, bool);
        uc0Var.D = this.f342970e;
        arrayMap.put(311, bool);
        return uc0Var;
    }
}
