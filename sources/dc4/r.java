package dc4;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes13.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f210073e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f210074f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f210075g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f210076h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(int i16, u uVar, long j16, long j17, Continuation continuation) {
        super(2, continuation);
        this.f210073e = i16;
        this.f210074f = uVar;
        this.f210075g = j16;
        this.f210076h = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f210073e, this.f210074f, this.f210075g, this.f210076h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210072d;
        u uVar = this.f210074f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l65.w wVar = uVar.f210088h;
            int size = (wVar == null || (arrayList = wVar.f296265l) == null) ? 0 : arrayList.size();
            int i17 = this.f210073e;
            if (i17 < size) {
                l65.w wVar2 = uVar.f210088h;
                kotlin.jvm.internal.o.d(wVar2);
                Long l16 = new Long(((l65.j) wVar2.f296265l.get(i17)).f296188c);
                long j16 = this.f210075g;
                long j17 = this.f210076h;
                this.f210072d = 1;
                uVar.getClass();
                if (kotlinx.coroutines.l.g(p1.f293216c, new t(j16, j17, l16, uVar, null), this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return uVar.f210088h;
    }
}
