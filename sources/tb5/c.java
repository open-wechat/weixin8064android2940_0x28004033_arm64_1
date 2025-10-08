package tb5;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.plugin.finder.detector.api.detect.BaseEventDetector;
import di5.p;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public Object f363389d;

    /* renamed from: e */
    public Object f363390e;

    /* renamed from: f */
    public Object f363391f;

    /* renamed from: g */
    public int f363392g;

    /* renamed from: h */
    public final /* synthetic */ Map f363393h;

    /* renamed from: i */
    public final /* synthetic */ BaseEventDetector f363394i;

    /* renamed from: m */
    public final /* synthetic */ ub5.a f363395m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Map map, BaseEventDetector baseEventDetector, ub5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f363393h = map;
        this.f363394i = baseEventDetector;
        this.f363395m = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f363393h, this.f363394i, this.f363395m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        ub5.a aVar;
        BaseEventDetector baseEventDetector;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f363392g;
        BaseEventDetector baseEventDetector2 = this.f363394i;
        Map map = this.f363393h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = ((sb5.f) entry.getValue()).f354650b;
                if (!(str == null || str.length() == 0)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            it = linkedHashMap.entrySet().iterator();
            aVar = this.f363395m;
            baseEventDetector = baseEventDetector2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f363391f;
            aVar = (ub5.a) this.f363390e;
            baseEventDetector = (BaseEventDetector) this.f363389d;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            FinderLiveErrorReportStruct finderLiveErrorReportStruct = new FinderLiveErrorReportStruct();
            finderLiveErrorReportStruct.f54318e = baseEventDetector.j();
            finderLiveErrorReportStruct.f54319f = finderLiveErrorReportStruct.b("opMsg", baseEventDetector.k((sb5.f) entry2.getValue(), aVar), true);
            baseEventDetector.a(finderLiveErrorReportStruct, (sb5.f) entry2.getValue(), aVar);
            finderLiveErrorReportStruct.f54317d = finderLiveErrorReportStruct.b("playerLeaksTrace", ((sb5.f) entry2.getValue()).f354650b, true);
            finderLiveErrorReportStruct.f54320g = baseEventDetector.h();
            m2.j(baseEventDetector.f201844e, "ilog report " + finderLiveErrorReportStruct.f54319f + " version: " + finderLiveErrorReportStruct.f54320g, null);
            finderLiveErrorReportStruct.k();
            this.f363389d = baseEventDetector;
            this.f363390e = aVar;
            this.f363391f = it;
            this.f363392g = 1;
            if (baseEventDetector.q(aVar, entry2, finderLiveErrorReportStruct, this) == aVar2) {
                return aVar2;
            }
        }
        baseEventDetector2.o(map);
        return f0.f319900a;
    }
}
