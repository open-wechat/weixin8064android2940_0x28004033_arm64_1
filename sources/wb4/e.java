package wb4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import ui3.y;
import ui3.z;

/* loaded from: classes12.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d */
    public Object f390388d;

    /* renamed from: e */
    public int f390389e;

    /* renamed from: f */
    public final /* synthetic */ j f390390f;

    /* renamed from: g */
    public final /* synthetic */ String f390391g;

    /* renamed from: h */
    public final /* synthetic */ n1 f390392h;

    /* renamed from: i */
    public final /* synthetic */ String f390393i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar, String str, n1 n1Var, String str2, Continuation continuation) {
        super(2, continuation);
        this.f390390f = jVar;
        this.f390391g = str;
        this.f390392h = n1Var;
        this.f390393i = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f390390f, this.f390391g, this.f390392h, this.f390393i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c0 c0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390389e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c0 c0Var2 = new c0();
            o0 o0Var = p1.f293216c;
            d dVar = new d(c0Var2, this.f390390f, this.f390393i, this.f390391g, null);
            this.f390388d = c0Var2;
            this.f390389e = 1;
            if (kotlinx.coroutines.l.g(o0Var, dVar, this) == aVar) {
                return aVar;
            }
            c0Var = c0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (c0) this.f390388d;
            ResultKt.throwOnFailure(obj);
        }
        boolean z16 = c0Var.f292771d;
        j jVar = this.f390390f;
        n1 n1Var = this.f390392h;
        if (z16) {
            long j16 = ((k) n1Var).f390414i;
            jVar.getClass();
            String path = this.f390391g;
            o.g(path, "path");
            kj3.p pVar = jVar.f390403m;
            if (pVar != null) {
                pVar.c(path, j16);
            }
            Object obj2 = jVar.f390403m;
            kj3.a aVar2 = obj2 instanceof kj3.a ? (kj3.a) obj2 : null;
            long jMin = aVar2 != null ? Math.min(aVar2.f290587c.c(), jVar.f390400g) : 0L;
            jVar.f390399f.setVisibility(8);
            y yVar = y.f373228n2;
            z zVar = jVar.f289929d;
            z.p(zVar, yVar, null, 2, null);
            y yVar2 = y.f373249u2;
            Bundle bundle = new Bundle();
            bundle.putLong("PARAM_1_LONG", jMin);
            zVar.l(yVar2, bundle);
            mb4.a.f303760a.b(111L);
        } else {
            m2.e("MicroMsg.EditorReadPlugin", "tts remux error, input text:" + ((k) n1Var).f390409d, null);
            jVar.A();
        }
        return f0.f319900a;
    }
}
