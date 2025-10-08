package ws2;

import android.content.Context;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f416916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f416917e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f416918f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f416919g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, long j16, String str, Continuation continuation) {
        super(2, continuation);
        this.f416917e = xVar;
        this.f416918f = j16;
        this.f416919g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f416917e, this.f416918f, this.f416919g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f416916d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f416916d = 1;
            if (j1.b(500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        x xVar = this.f416917e;
        synchronized (xVar.f416927q) {
            if (xVar.f416927q.get()) {
                z16 = true;
            } else {
                xVar.f416927q.set(true);
                z16 = false;
            }
        }
        if (!z16) {
            LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
            String str = this.f416919g;
            if (lifecycleScope != null) {
                o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScope, kotlinx.coroutines.internal.b0.f293133a, null, new v(xVar, str, null), 2, null);
            }
            if (str == null) {
                str = "";
            }
            long j16 = this.f416918f;
            Context context = xVar.f272324e;
            if (context instanceof BaseMvvmActivity) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity");
                ft4.f stateCenter = ((BaseMvvmActivity) context).getStateCenter();
                if (stateCenter != null) {
                    stateCenter.v(new tc0.j(j16, str, true));
                }
            }
        }
        return f0.f319900a;
    }
}
