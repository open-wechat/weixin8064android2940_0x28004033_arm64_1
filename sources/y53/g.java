package y53;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.storage.i8;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f430077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f430078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f430079f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f430080g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f430081h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f430082i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Intent f430083m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f430084n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i f430085o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(kotlinx.coroutines.flow.j jVar, h0 h0Var, i8 i8Var, boolean z16, Context context, Intent intent, int i16, i iVar, Continuation continuation) {
        super(2, continuation);
        this.f430078e = jVar;
        this.f430079f = h0Var;
        this.f430080g = i8Var;
        this.f430081h = z16;
        this.f430082i = context;
        this.f430083m = intent;
        this.f430084n = i16;
        this.f430085o = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f430078e, this.f430079f, this.f430080g, this.f430081h, this.f430082i, this.f430083m, this.f430084n, this.f430085o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430077d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar = new f(this.f430079f, this.f430080g, this.f430081h, this.f430082i, this.f430083m, this.f430084n, this.f430085o);
            this.f430077d = 1;
            if (this.f430078e.a(fVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
