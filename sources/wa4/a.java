package wa4;

import ch0.h;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import yq4.d1;

/* loaded from: classes4.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f390226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f390227e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d1 d1Var, Continuation continuation) {
        super(2, continuation);
        this.f390227e = d1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f390227e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390226d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                va4.a aVar2 = new va4.a(this.f390227e);
                this.f390226d = 1;
                if (h.a(aVar2, 0L, null, this, 3, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.VibrateFileHelper", "error in get cgi process ringback", null);
        }
        return f0.f319900a;
    }
}
