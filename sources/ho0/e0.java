package ho0;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f263522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f263523e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(o0 o0Var, String str) {
        super(1);
        this.f263522d = o0Var;
        this.f263523e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        io0.d dVar = this.f263522d.f263574f;
        dVar.getClass();
        String groupID = this.f263523e;
        kotlin.jvm.internal.o.g(groupID, "groupID");
        ConcurrentHashMap concurrentHashMap = dVar.f271473b;
        io0.b bVar = (io0.b) concurrentHashMap.get(groupID);
        concurrentHashMap.put(groupID, bVar != null ? io0.b.a(bVar, fFloatValue, 0.0f, false, 6, null) : new io0.b(fFloatValue, 0.0f, false, 4, null));
        dVar.a();
        return oh5.f0.f319900a;
    }
}
