package t43;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class h extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f361435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f361436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f361437f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d53.c f361438g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q43.f f361439h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f361440i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, e eVar, g gVar, d53.c cVar, q43.f fVar, f fVar2, Continuation continuation) {
        super(2, continuation);
        this.f361435d = str;
        this.f361436e = eVar;
        this.f361437f = gVar;
        this.f361438g = cVar;
        this.f361439h = fVar;
        this.f361440i = fVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f361435d, this.f361436e, this.f361437f, this.f361438g, this.f361439h, this.f361440i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("notify ui listener, id: ");
        sb6.append(this.f361435d);
        sb6.append(" , state: ");
        e eVar = this.f361436e;
        sb6.append(eVar.name());
        m2.e("MediaGallery.ScopeLiveStateManager", sb6.toString(), null);
        this.f361437f.d(this.f361438g, this.f361439h, eVar, this.f361440i);
        return f0.f319900a;
    }
}
