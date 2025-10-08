package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.launching.m9;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.df5;
import wq4.u17;
import wq4.u20;
import wq4.v17;
import wq4.w17;
import wq4.x17;

/* loaded from: classes8.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f308167d;

    /* renamed from: e, reason: collision with root package name */
    public int f308168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f308169f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f308170g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ UUID f308171h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(boolean z16, List list, UUID uuid, Continuation continuation) {
        super(2, continuation);
        this.f308169f = z16;
        this.f308170g = list;
        this.f308171h = uuid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f308169f, this.f308170g, this.f308171h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        m9 m9Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308168e;
        UUID uuid = this.f308171h;
        f0 f0Var = f0.f319900a;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                m9 m9VarFa = h9.Fa();
                if (m9VarFa == null) {
                    return f0Var;
                }
                boolean z16 = this.f308169f;
                List<String> list = this.f308170g;
                if (!z16) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (m9VarFa.G0((String) obj2) == null) {
                            arrayList.add(obj2);
                        }
                    }
                    list = arrayList;
                }
                if (list.isEmpty()) {
                    m2.s("MicroMsg.AppBrand.CmdGetJsApiControlBytes", "doSyncJsApiControlBytes need sync appIdList is empty, requestId:" + uuid, null);
                    return f0Var;
                }
                c91.e eVar = new c91.e();
                df5 df5Var = eVar.f64420a;
                u20 u20Var = new u20();
                u20Var.f411239f = 1;
                ((u17) df5Var).f411234e = u20Var;
                LinkedList linkedList = ((u17) df5Var).f411233d;
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
                for (String str : list) {
                    w17 w17Var = new w17();
                    w17Var.f413079d = str;
                    w17Var.f413080e = 1;
                    arrayList2.add(w17Var);
                }
                linkedList.addAll(arrayList2);
                this.f308167d = m9VarFa;
                this.f308168e = 1;
                Object objH = c91.c.h(eVar, this);
                if (objH == aVar) {
                    return aVar;
                }
                m9Var = m9VarFa;
                obj = objH;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m9Var = (m9) this.f308167d;
                ResultKt.throwOnFailure(obj);
            }
            LinkedList<x17> appinfo_list = ((v17) obj).f412162d;
            kotlin.jvm.internal.o.f(appinfo_list, "appinfo_list");
            for (x17 x17Var : appinfo_list) {
                m9Var.x0(x17Var.f413937d.f413079d, x17Var.f413938e);
            }
            m2.j("MicroMsg.AppBrand.CmdGetJsApiControlBytes", "doSyncJsApiControlBytes flush completed, requestId:" + uuid, null);
        } catch (com.tencent.mm.plugin.appbrand.networking.p e16) {
            m2.e("MicroMsg.AppBrand.CmdGetJsApiControlBytes", "doSyncJsApiControlBytes cgi.send failed:" + e16 + ", requestId:" + uuid, null);
        }
        return f0Var;
    }
}
