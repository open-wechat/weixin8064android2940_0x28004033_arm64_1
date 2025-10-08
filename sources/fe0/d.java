package fe0;

import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import rg0.j1;
import wq4.r05;
import wq4.s05;

/* loaded from: classes4.dex */
public final class d extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f227977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zn4.a f227978e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WebViewExWindowCloseEvent f227979f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f227980g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(zn4.a aVar, WebViewExWindowCloseEvent webViewExWindowCloseEvent, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f227978e = aVar;
        this.f227979f = webViewExWindowCloseEvent;
        this.f227980g = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f227978e, this.f227979f, this.f227980g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227977d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r05 r05Var = new r05();
            zn4.a aVar2 = this.f227978e;
            r05Var.f408615f = aVar2.o();
            r05Var.f408613d = aVar2.k();
            Object objL = j1.u().d().l(274436, null);
            String str = objL instanceof String ? (String) objL : null;
            if (str == null) {
                str = "";
            }
            r05Var.f408614e = str;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 268;
            lVar.f66576c = "/cgi-bin/micromsg-bin/privacypolicychoise";
            lVar.f66574a = r05Var;
            lVar.f66575b = new s05();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            this.f227977d = 1;
            obj = ch0.h.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CommonLiteAppGuidanceManager", "closeWindow " + fVar.f66521b + ':' + fVar.f66520a + ':' + fVar.f66522c, null);
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        c cVar = new c(this.f227979f, this.f227980g, null);
        this.f227977d = 2;
        if (kotlinx.coroutines.l.g(f3Var, cVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
