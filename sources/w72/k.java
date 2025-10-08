package w72;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f389553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f389554e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f389555f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j16, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f389554e = j16;
        this.f389555f = viewGroup;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f389554e, this.f389555f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f389553d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f389553d = 1;
            if (j1.b(this.f389554e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ViewGroup viewGroup = this.f389555f;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        return f0.f319900a;
    }
}
