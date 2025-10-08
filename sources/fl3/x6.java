package fl3;

import com.tencent.mm.sdk.platformtools.da;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;

/* loaded from: classes.dex */
public final class x6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f231523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(String str, Continuation continuation) {
        super(2, continuation);
        this.f231523d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x6(this.f231523d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x6 x6Var = (x6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            Map mapC = da.c(this.f231523d, "msg", null);
            kotlin.jvm.internal.o.d(mapC);
            ArrayList arrayList = new ArrayList(mapC.size());
            for (Map.Entry entry : mapC.entrySet()) {
                arrayList.add(((String) entry.getKey()) + '[' + ((String) entry.getValue()) + ']');
            }
            String strE0 = ph5.n0.e0(arrayList, "\n", null, null, 0, null, null, 62, null);
            String str = String.format("MMXmlParser_" + kc.c() + ".txt", Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str, "format(...)");
            qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
            byte[] bytes = strE0.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            ((l80.h) b1Var).Fa(str, bytes, true);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Repairer.RepairerXmlToJSONDemo", e16, "mm_xml_parser", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
