package wl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f393385d;

    /* renamed from: e */
    public final /* synthetic */ t f393386e;

    /* renamed from: f */
    public final /* synthetic */ int f393387f;

    /* renamed from: g */
    public final /* synthetic */ int f393388g;

    /* renamed from: h */
    public final /* synthetic */ int f393389h;

    /* renamed from: i */
    public final /* synthetic */ boolean f393390i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, int i16, int i17, int i18, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f393386e = tVar;
        this.f393387f = i16;
        this.f393388g = i17;
        this.f393389h = i18;
        this.f393390i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f393386e, this.f393387f, this.f393388g, this.f393389h, this.f393390i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393385d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t tVar = this.f393386e;
            if (tVar.A) {
                m2.e("MicroMsg.Camera.Camera1Impl", "is taking picture ignore", null);
                return null;
            }
            b bVar = tVar.f393401y;
            tVar.z(bVar.f393324g, bVar.f393322e, 2);
            t tVar2 = this.f393386e;
            tVar2.A = true;
            int i17 = this.f393387f;
            int i18 = this.f393388g;
            int i19 = this.f393389h;
            boolean z16 = this.f393390i;
            this.f393385d = 1;
            obj = t.J(tVar2, i17, i18, i19, z16, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
