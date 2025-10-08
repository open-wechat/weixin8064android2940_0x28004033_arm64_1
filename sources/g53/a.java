package g53;

import c53.s;
import com.tencent.mm.sdk.platformtools.m2;
import d53.c;
import d53.d;
import d53.e;
import d53.f;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class a extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ String f236149d;

    /* renamed from: e */
    public final /* synthetic */ d f236150e;

    /* renamed from: f */
    public final /* synthetic */ f f236151f;

    /* renamed from: g */
    public final /* synthetic */ c f236152g;

    /* renamed from: h */
    public final /* synthetic */ e f236153h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, d dVar, f fVar, c cVar, e eVar, Continuation continuation) {
        super(2, continuation);
        this.f236149d = str;
        this.f236150e = dVar;
        this.f236151f = fVar;
        this.f236152g = cVar;
        this.f236153h = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f236149d, this.f236150e, this.f236151f, this.f236152g, this.f236153h, continuation);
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
        sb6.append(this.f236149d);
        sb6.append(" , state: ");
        d dVar = this.f236150e;
        sb6.append(dVar.name());
        m2.e("MediaGallery.ScopeVideoStateManager", sb6.toString(), null);
        ((s) this.f236151f).N(this.f236152g, dVar, this.f236153h);
        return f0.f319900a;
    }
}
