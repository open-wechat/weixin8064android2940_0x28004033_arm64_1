package e92;

import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import o32.g;
import oh5.f0;
import oh5.n;
import vh5.l;
import x52.nl;

/* loaded from: classes6.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public long f219876d;

    /* renamed from: e, reason: collision with root package name */
    public int f219877e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f219878f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f219879g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(2, continuation);
        this.f219879g = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a aVar = new a(this.f219879g, continuation);
        aVar.f219878f = obj;
        return aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long jIntValue;
        x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f219877e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = (x0) this.f219878f;
            nl nlVar = nl.f420402a;
            jIntValue = ((Number) ((g) ((n) nl.f420498m).getValue()).p()).intValue();
            x0Var = x0Var2;
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jIntValue = this.f219876d;
            x0Var = (x0) this.f219878f;
            ResultKt.throwOnFailure(obj);
        }
        while (y0.h(x0Var)) {
            b bVar = this.f219879g;
            if (!bVar.f219881e) {
                break;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                d dVar = bVar.f219880d;
                if (dVar != null) {
                    ((KtvRenderLayoutView) dVar).b();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 < jIntValue) {
                    this.f219878f = x0Var;
                    this.f219876d = jIntValue;
                    this.f219877e = 1;
                    if (j1.b(jIntValue - jCurrentTimeMillis2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    this.f219878f = x0Var;
                    this.f219876d = jIntValue;
                    this.f219877e = 2;
                    if (j1.b(jIntValue, this) == aVar) {
                        return aVar;
                    }
                }
            } catch (Throwable th6) {
                System.currentTimeMillis();
                throw th6;
            }
        }
        return f0.f319900a;
    }
}
