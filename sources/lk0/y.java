package lk0;

import com.google.protobuf.k8;
import com.google.protobuf.t9;
import java.util.List;
import kotlin.jvm.internal.h0;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h0 f298578d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(h0 h0Var) {
        super(1);
        this.f298578d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.flutter.plugin.proto.x builder = com.tencent.mm.flutter.plugin.proto.y.f64110h.toBuilder();
        String strOptString = it.optString("type");
        strOptString.getClass();
        builder.f64106d |= 1;
        builder.f64107e = strOptString;
        builder.onChanged();
        JSONObject jSONObjectOptJSONObject = it.optJSONObject("rect");
        com.tencent.mm.flutter.plugin.proto.u builder2 = com.tencent.mm.flutter.plugin.proto.v.f64098m.toBuilder();
        double dOptDouble = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("x", 0.0d) : 0.0d;
        builder2.f64093d |= 1;
        builder2.f64094e = dOptDouble;
        builder2.onChanged();
        double dOptDouble2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("y", 0.0d) : 0.0d;
        builder2.f64093d |= 2;
        builder2.f64095f = dOptDouble2;
        builder2.onChanged();
        double dOptDouble3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("w", 0.0d) : 0.0d;
        builder2.f64093d |= 4;
        builder2.f64096g = dOptDouble3;
        builder2.onChanged();
        double dOptDouble4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("h", 0.0d) : 0.0d;
        builder2.f64093d |= 8;
        builder2.f64097h = dOptDouble4;
        builder2.onChanged();
        com.tencent.mm.flutter.plugin.proto.v vVarBuildPartial = builder2.buildPartial();
        if (!vVarBuildPartial.isInitialized()) {
            throw com.google.protobuf.a.newUninitializedMessageException((k8) vVarBuildPartial);
        }
        t9 t9Var = builder.f64109g;
        if (t9Var == null) {
            builder.f64108f = vVarBuildPartial;
            builder.onChanged();
        } else {
            t9Var.i(vVarBuildPartial);
        }
        builder.f64106d |= 2;
        com.tencent.mm.flutter.plugin.proto.y yVarBuildPartial = builder.buildPartial();
        if (!yVarBuildPartial.isInitialized()) {
            throw com.google.protobuf.a.newUninitializedMessageException((k8) yVarBuildPartial);
        }
        ((List) this.f298578d.f292782d).add(yVarBuildPartial);
        return f0.f319900a;
    }
}
