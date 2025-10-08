package u30;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f369233d;

    /* renamed from: e, reason: collision with root package name */
    public Object f369234e;

    /* renamed from: f, reason: collision with root package name */
    public int f369235f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h30.h f369236g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f369237h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(h30.h hVar, s sVar, Continuation continuation) {
        super(2, continuation);
        this.f369236g = hVar;
        this.f369237h = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f369236g, this.f369237h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strNa;
        Object objC;
        Object objA;
        StringBuilder sb6;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f369235f;
        f0 f0Var = f0.f319900a;
        String str = "MicroMsg.ImgUpload.SendImgPreFeatureService";
        s sVar = this.f369237h;
        h30.h hVar = this.f369236g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (y1.c(hVar.f258640e)) {
                m2.j("MicroMsg.ImgUpload.SendImgPreFeatureService", "[" + hVar.f258637b + "] img is gif no need to build " + hVar.f258640e, null);
                return f0Var;
            }
            boolean z16 = s.f369251n;
            sVar.getClass();
            strNa = sVar.Na(hVar.f258640e, hVar.f258639d);
            us4.h hVar2 = (us4.h) ((oh5.n) sVar.f369255f).getValue();
            this.f369233d = strNa;
            this.f369235f = 1;
            objC = hVar2.c(strNa, this);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sb6 = (StringBuilder) this.f369234e;
                str = (String) this.f369233d;
                ResultKt.throwOnFailure(obj);
                objA = obj;
                sb6.append(objA);
                m2.j(str, sb6.toString(), null);
                return f0Var;
            }
            strNa = (String) this.f369233d;
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        if (((Boolean) objC).booleanValue()) {
            m2.j("MicroMsg.ImgUpload.SendImgPreFeatureService", "inFlow " + strNa, null);
            us4.i.d((LifecycleScope) ((oh5.n) sVar.f369257h).getValue(), null, new k(sVar, hVar, strNa, null), 1, null);
            return f0Var;
        }
        ql3.f.INSTANCE.idkeyStat(1949L, 1L, 1L, false);
        StringBuilder sb7 = new StringBuilder();
        sb7.append("already in flow check:");
        sb7.append(strNa);
        sb7.append(" inFlow:");
        us4.h hVar3 = (us4.h) ((oh5.n) sVar.f369255f).getValue();
        this.f369233d = "MicroMsg.ImgUpload.SendImgPreFeatureService";
        this.f369234e = sb7;
        this.f369235f = 2;
        objA = hVar3.a(this);
        if (objA == aVar) {
            return aVar;
        }
        sb6 = sb7;
        sb6.append(objA);
        m2.j(str, sb6.toString(), null);
        return f0Var;
    }
}
