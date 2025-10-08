package ka2;

import android.content.res.Resources;
import ch0.j;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f287976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f287977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f287978f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f287979g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c0 f287980h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(m82.h hVar, Continuation continuation, w wVar, boolean z16, c0 c0Var) {
        super(2, continuation);
        this.f287977e = hVar;
        this.f287978f = wVar;
        this.f287979g = z16;
        this.f287980h = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f287977e, continuation, this.f287978f, this.f287979g, this.f287980h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f287976d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m82.a aVar2 = (m82.a) ((m82.b) this.f287977e).f303333b;
            m2.j("FinderLiveMicCoverPlugin", "updateMicSeatInfo fail: " + aVar2, null);
            j jVar = aVar2.f303331a;
            w wVar = this.f287978f;
            if (jVar == null || (string = jVar.f23799g) == null) {
                string = wVar.f3734d.getContext().getResources().getString(R.string.f47666e75);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            if (this.f287979g) {
                o0 o0Var = p1.f293214a;
                f3 f3Var = b0.f293133a;
                u uVar = new u(wVar, string, null);
                this.f287976d = 1;
                if (kotlinx.coroutines.l.g(f3Var, uVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f287980h.f292771d = false;
        return f0.f319900a;
    }
}
