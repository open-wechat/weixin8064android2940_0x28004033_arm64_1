package fl3;

import java.io.StringReader;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class v6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f231502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(String str, Continuation continuation) {
        super(2, continuation);
        this.f231502d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v6(this.f231502d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v6 v6Var = (v6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            String strE = null;
            try {
                ta5.e eVar = new ta5.e(new ta5.h(new StringReader(new JSONObject(this.f231502d).toString())));
                Character ch6 = ta5.i.f362883a;
                strE = ta5.i.e(eVar, null, ta5.j.f362892e);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Json.XmlToJsonUtil", e16, "toXml", new Object[0]);
            }
            if (strE == null) {
                strE = "";
            }
            String str = String.format("json_to_xml_" + kc.c() + ".txt", Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str, "format(...)");
            qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
            byte[] bytes = strE.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            ((l80.h) b1Var).Fa(str, bytes, true);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Repairer.RepairerXmlToJSONDemo", e17, "json_to_xml", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
