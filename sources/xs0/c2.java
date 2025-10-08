package xs0;

import com.tencent.mm.modelcontrol.VideoTransPara;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ List f427325d;

    /* renamed from: e */
    public final /* synthetic */ VideoTransPara f427326e;

    /* renamed from: f */
    public final /* synthetic */ int f427327f;

    /* renamed from: g */
    public final /* synthetic */ int f427328g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(List list, VideoTransPara videoTransPara, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f427325d = list;
        this.f427326e = videoTransPara;
        this.f427327f = i16;
        this.f427328g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(this.f427325d, this.f427326e, this.f427327f, this.f427328g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f427325d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            e80.x0 x0VarAa = ((d80.f2) ((e80.y0) bv4.n0.c(e80.y0.class))).aa(str);
            com.tencent.mm.plugin.vlog.model.b bVar = x0VarAa != null ? new com.tencent.mm.plugin.vlog.model.b(str, 0L, x0VarAa.f219713d) : null;
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        com.tencent.mm.plugin.vlog.model.a aVarB = com.tencent.mm.plugin.vlog.model.d.b(com.tencent.mm.plugin.vlog.model.d.f165504a, arrayList, this.f427326e, this.f427327f, this.f427328g, false, 0, 32, null);
        if (aVarB.f165466a == 0) {
            return new Integer(aVarB.f165469d);
        }
        return null;
    }
}
