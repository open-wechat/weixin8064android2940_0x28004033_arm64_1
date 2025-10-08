package i52;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f267035d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileCardFragment f267036e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(FinderProfileCardFragment finderProfileCardFragment, Continuation continuation) {
        super(2, continuation);
        this.f267036e = finderProfileCardFragment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f267036e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQ0;
        Context context;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267035d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            this.f267035d = 1;
            objQ0 = bVar.Q0(8, this);
            if (objQ0 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objQ0 = ((Result) obj).getValue();
        }
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(objQ0);
        FinderProfileCardFragment finderProfileCardFragment = this.f267036e;
        if (zM318isSuccessimpl) {
            ah0.v.V(new y(finderProfileCardFragment));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objQ0);
        if (thM314exceptionOrNullimpl != null) {
            ch0.j jVar = thM314exceptionOrNullimpl instanceof ch0.j ? (ch0.j) thM314exceptionOrNullimpl : null;
            if (jVar != null && (context = finderProfileCardFragment.getContext()) != null) {
                ah0.v.V(new z(context, jVar));
            }
        }
        return oh5.f0.f319900a;
    }
}
