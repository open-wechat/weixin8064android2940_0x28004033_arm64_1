package n52;

import ch0.h;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import g32.i4;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.wh1;

/* loaded from: classes.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f308919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f308920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f308921f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f308922g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f308920e = cVar;
        this.f308921f = str;
        this.f308922g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f308920e, this.f308921f, this.f308922g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308919d;
        c cVar = this.f308920e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = cVar.f308926f;
            StringBuilder sb6 = new StringBuilder("[sendBlueGift-enter] itemID = ");
            String str2 = this.f308921f;
            sb6.append(str2);
            m2.j(str, sb6.toString(), null);
            wh1 wh1Var = new wh1();
            wh1Var.set(1, i4.f235504a.a(23090));
            wh1Var.set(3, Long.valueOf(((zd2.x0) cVar.f308925e.a(zd2.x0.class)).f444313m));
            tb2.e eVar = cVar.f308925e;
            wh1Var.set(4, ((zd2.x0) eVar.a(zd2.x0.class)).f444321u);
            wh1Var.set(2, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0)));
            wh1Var.set(6, Integer.valueOf(Integer.parseInt(str2)));
            byte[] bArr = ((zd2.x0) eVar.a(zd2.x0.class)).f444314n;
            if (bArr != null) {
                wh1Var.set(5, new com.tencent.mm.protobuf.g(bArr, 0, bArr.length));
            }
            i iVarD = wh1Var.d();
            this.f308919d = 1;
            obj = h.b(iVarD, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j(cVar.f308926f, "[sendBlueGift] errCode = " + fVar.f66521b + ", errType = " + fVar.f66520a, null);
        Result.Companion companion = Result.INSTANCE;
        this.f308922g.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.valueOf(fVar.b()))));
        return f0.f319900a;
    }
}
