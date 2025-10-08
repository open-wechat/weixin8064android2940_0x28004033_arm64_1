package wl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ql0.x;
import vn.d1;

/* loaded from: classes13.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f393342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f393343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f393344f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d1 f393345g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(byte[] bArr, t tVar, d1 d1Var, Continuation continuation) {
        super(2, continuation);
        this.f393343e = bArr;
        this.f393344f = tVar;
        this.f393345g = d1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f393343e, this.f393344f, this.f393345g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393342d;
        f0 f0Var = f0.f319900a;
        byte[] data = this.f393343e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (data != null) {
                kotlin.jvm.internal.o.f(data, "$data");
                if (!(data.length == 0)) {
                    x xVar = this.f393344f.f384194h;
                    if (xVar != null) {
                        kotlin.jvm.internal.o.f(data, "$data");
                        this.f393342d = 1;
                        th5.n nVar = new th5.n(uh5.f.b(this));
                        rl0.c.f346827a.b();
                        xVar.l(new ql0.g(xVar, data, nVar, null));
                        Object objA = nVar.a();
                        if (objA != aVar) {
                            objA = f0Var;
                        }
                        if (objA == aVar) {
                            return aVar;
                        }
                    }
                }
            }
            m2.e("MicroMsg.Camera.Camera1Impl", "onPreviewFrame, frame data is null!!", null);
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.f393345g.a(data);
        return f0Var;
    }
}
