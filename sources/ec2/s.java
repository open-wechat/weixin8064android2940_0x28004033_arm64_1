package ec2;

import android.view.ViewConfiguration;
import com.tencent.mm.plugin.finder.live.multistream.MultiStreamRecyclerView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f220445d;

    /* renamed from: e */
    public final /* synthetic */ MultiStreamRecyclerView f220446e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(MultiStreamRecyclerView multiStreamRecyclerView, Continuation continuation) {
        super(2, continuation);
        this.f220446e = multiStreamRecyclerView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f220446e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f220445d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
            this.f220445d = 1;
            if (j1.b(doubleTapTimeout, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        di5.a aVar2 = this.f220446e.f105871r2;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return f0.f319900a;
    }
}
