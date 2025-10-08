package fl3;

import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f231487d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(String str, Continuation continuation) {
        super(2, continuation);
        this.f231487d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t6(this.f231487d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t6 t6Var = (t6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            JSONObject jSONObjectA = ta5.m.f362898a.a(this.f231487d);
            if (jSONObjectA == null || (string = jSONObjectA.toString()) == null) {
                string = "";
            }
            String str = String.format("xml_to_json_" + kc.c() + ".txt", Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str, "format(...)");
            qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
            byte[] bytes = string.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            ((l80.h) b1Var).Fa(str, bytes, true);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Repairer.RepairerXmlToJSONDemo", e16, "xml_to_json", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
