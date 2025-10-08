package r43;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import q43.f;
import q43.j;
import q43.k;
import vh5.l;

/* loaded from: classes3.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f341955d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f341956e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f341957f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f341958g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, j jVar, k kVar, f fVar, Continuation continuation) {
        super(2, continuation);
        this.f341955d = str;
        this.f341956e = jVar;
        this.f341957f = kVar;
        this.f341958g = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f341955d, this.f341956e, this.f341957f, this.f341958g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("notify ui listener, id: ");
        sb6.append(this.f341955d);
        sb6.append(" , state: ");
        j jVar = this.f341956e;
        sb6.append(jVar.name());
        m2.e("MediaGallery.ScopeImageStateManager", sb6.toString(), null);
        this.f341957f.c(jVar, this.f341958g);
        return f0.f319900a;
    }
}
