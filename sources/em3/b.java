package em3;

import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import di5.p;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import pp2.f5;
import vh5.l;

/* loaded from: classes9.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f222089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f222090e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, String str, Continuation continuation) {
        super(2, continuation);
        this.f222089d = j16;
        this.f222090e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f222089d, this.f222090e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long j16 = this.f222089d;
        if (j16 == 0) {
            return null;
        }
        oh5.l lVarEh = ((w6) ((f5) n0.c(f5.class))).eh(j16, this.f222090e, 2);
        return new a((FinderObject) lVarEh.f319908e, ((Boolean) lVarEh.f319907d).booleanValue());
    }
}
