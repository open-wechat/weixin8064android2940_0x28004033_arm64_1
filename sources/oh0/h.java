package oh0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import z82.m;

/* loaded from: classes14.dex */
public final class h extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ j f319506d;

    /* renamed from: e */
    public final /* synthetic */ long f319507e;

    /* renamed from: f */
    public final /* synthetic */ byte[] f319508f;

    /* renamed from: g */
    public final /* synthetic */ int f319509g;

    /* renamed from: h */
    public final /* synthetic */ int f319510h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, long j16, byte[] bArr, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f319506d = jVar;
        this.f319507e = j16;
        this.f319508f = bArr;
        this.f319509g = i16;
        this.f319510h = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f319506d, this.f319507e, this.f319508f, this.f319509g, this.f319510h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        j jVar = this.f319506d;
        jVar.f319513b.Process(this.f319507e, this.f319508f, this.f319509g, this.f319510h, iArr, new int[1], iArr2, iArr3);
        int i16 = iArr3[0];
        int i17 = this.f319510h;
        if (i16 != -1) {
            int i18 = jVar.f319517f + i16;
            jVar.f319517f = i18;
            e eVar = jVar.f319515d;
            if (eVar != null) {
                int i19 = jVar.f319516e;
                float f16 = i18 / i19;
                float f17 = i17;
                m mVar = (m) eVar;
                y82.a aVar2 = mVar.f442823a.f442830b;
                if (aVar2 != null) {
                    aVar2.b(mVar.f442824b.f2682a, i16, i18, f16, i19, f17);
                }
            }
            jVar.f319516e++;
        }
        e eVar2 = jVar.f319515d;
        if (eVar2 != null) {
            boolean z16 = iArr[0] == 1;
            int i26 = iArr2[0];
            float f18 = i17;
            m mVar2 = (m) eVar2;
            y82.a aVar3 = mVar2.f442823a.f442830b;
            if (aVar3 != null) {
                aVar3.e(mVar2.f442824b.f2682a, i26, z16, f18);
            }
        }
        return f0.f319900a;
    }
}
