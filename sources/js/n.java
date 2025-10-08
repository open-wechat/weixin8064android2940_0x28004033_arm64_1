package js;

import bv4.n0;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f283328d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283329e;

    /* renamed from: f, reason: collision with root package name */
    public Object f283330f;

    /* renamed from: g, reason: collision with root package name */
    public Object f283331g;

    /* renamed from: h, reason: collision with root package name */
    public Object f283332h;

    /* renamed from: i, reason: collision with root package name */
    public int f283333i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f283334m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ bn4.b f283335n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ a0 f283336o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g73.f f283337p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f283338q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f283339r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f283340s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(boolean z16, bn4.b bVar, a0 a0Var, g73.f fVar, String str, com.tencent.mm.pluginsdk.model.app.d dVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f283334m = z16;
        this.f283335n = bVar;
        this.f283336o = a0Var;
        this.f283337p = fVar;
        this.f283338q = str;
        this.f283339r = dVar;
        this.f283340s = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f283334m, this.f283335n, this.f283336o, this.f283337p, this.f283338q, this.f283339r, this.f283340s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ap4.e eVar;
        String string;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283333i;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        bn4.b bVar = this.f283335n;
        a0 a0Var = this.f283336o;
        g73.f fVar = this.f283337p;
        String str2 = this.f283338q;
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f283339r;
        long j16 = this.f283340s;
        this.f283328d = bVar;
        this.f283329e = a0Var;
        this.f283330f = fVar;
        this.f283331g = str2;
        this.f283332h = dVar;
        this.f283333i = 1;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
        rVar.j();
        ((qo4.r) ((ro4.f) n0.c(ro4.f.class))).getClass();
        ap4.e eVar2 = new ap4.e();
        m mVar = new m(a0Var, fVar, rVar, str2, bVar, dVar, eVar2, j16);
        if (this.f283334m) {
            bn4.a aVar2 = (bn4.a) bVar.getCustom(bVar.f17155e + 8);
            String str3 = "";
            if (aVar2 == null || (string = aVar2.getString(aVar2.f437857d + 3)) == null) {
                string = "";
            }
            a aVar3 = a0Var.f283259i.f283272k;
            if (aVar3 != null && (str = aVar3.f283255a) != null) {
                str3 = str;
            }
            eVar = eVar2;
            eVar.f8628h = str3;
            eVar.f8630j = string;
        } else {
            eVar = eVar2;
        }
        ap4.g gVar = new ap4.g();
        gVar.f8637c = mVar;
        gVar.f8644j = fVar.getLong(fVar.f236587d + 0);
        gVar.f8649o = fVar.getString(fVar.f236587d + 3);
        gVar.f8636b = 3;
        gVar.f8635a = 5;
        gVar.f8638d = str2;
        gVar.f8650p = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        eVar.d(gVar);
        rVar.l(new l(a0Var, eVar));
        Object objI = rVar.i();
        return objI == aVar ? aVar : objI;
    }
}
