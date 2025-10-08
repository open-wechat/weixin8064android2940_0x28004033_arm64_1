package ho0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f263579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ do0.d f263580e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f263581f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ko0.t f263582g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, do0.d dVar, List list, ko0.t tVar, Continuation continuation) {
        super(2, continuation);
        this.f263579d = sVar;
        this.f263580e = dVar;
        this.f263581f = list;
        this.f263582g = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f263579d, this.f263580e, this.f263581f, this.f263582g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p pVar = (p) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJID mjid = this.f263580e.f215120a;
        ko0.t tVar = this.f263582g;
        MJTime mJTime = tVar.f291816f;
        s sVar = this.f263579d;
        sVar.getClass();
        String str = tVar.f291812b;
        do0.d dVar = new do0.d(mjid, str);
        ko0.m mVar = (ko0.m) ((oh5.n) sVar.f263594e).getValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (mVar != null) {
            ConcurrentHashMap concurrentHashMap = sVar.f263595f;
            List<CaptionItem> list = this.f263581f;
            concurrentHashMap.put(dVar, Integer.valueOf(list.size()));
            sVar.f263596g.put(dVar, new ArrayList());
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (CaptionItem captionItem : list) {
                String string = UUID.randomUUID().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String string2 = UUID.randomUUID().toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                m mVar2 = new m(mjid, captionItem, mJTime);
                String text = captionItem.getText();
                kotlin.jvm.internal.o.f(text, "getText(...)");
                MJID mjid2 = mjid;
                kotlinx.coroutines.l.d(mVar.f291794i, mVar.f291792g, null, new ko0.g(new ko0.d(string, ph5.b0.c(new ko0.c(string, string2, new ko0.p(wk5.i0.r(text, "\n", "", true), str, tVar.f291813c, mVar2)))), mVar, null), 2, null);
                arrayList.add(f0Var);
                mjid = mjid2;
            }
        }
        return f0Var;
    }
}
