package t42;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import wq4.e04;

/* loaded from: classes2.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f361102d;

    /* renamed from: e */
    public final /* synthetic */ e04 f361103e;

    /* renamed from: f */
    public final /* synthetic */ p f361104f;

    /* renamed from: g */
    public final /* synthetic */ PAGView f361105g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(e04 e04Var, p pVar, PAGView pAGView, Continuation continuation) {
        super(2, continuation);
        this.f361103e = e04Var;
        this.f361104f = pVar;
        this.f361105g = pAGView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f361103e, this.f361104f, this.f361105g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f361102d;
        p pVar = this.f361104f;
        e04 e04Var = this.f361103e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            yi.j jVarA = pe2.d.f326752a.a();
            String string = e04Var.getString(0);
            if (string == null) {
                string = "";
            }
            String str = pVar.f361145y;
            this.f361102d = 1;
            obj = ((cy0.m) jVarA).h(string, str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PAGFile pAGFile = (PAGFile) obj;
        com.tencent.mm.sdk.platformtools.m2.j(pVar.f361145y, e04Var.getString(0) + " loading finish. " + pAGFile, null);
        if (pAGFile != null) {
            pVar.f361146z = e04Var.getString(0);
            this.f361105g.setComposition(pAGFile);
        }
        return oh5.f0.f319900a;
    }
}
