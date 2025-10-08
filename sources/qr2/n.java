package qr2;

import com.tencent.mm.plugin.voip.model.g2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import sr2.b0;

/* loaded from: classes12.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f339344d;

    /* renamed from: e */
    public final /* synthetic */ t f339345e;

    /* renamed from: f */
    public final /* synthetic */ String f339346f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f339345e = tVar;
        this.f339346f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f339345e, this.f339346f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339344d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                g2 g2Var = this.f339345e.f339365o;
                String str = this.f339346f;
                this.f339344d = 1;
                g2Var.getClass();
                obj = tl3.f0.b(str, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            cm3.i iVar = (cm3.i) obj;
            if (iVar.f25288m != cm3.g.f25272g) {
                b0.f358301d.r(iVar);
            } else {
                b0.f358301d.r(null);
            }
        } catch (Exception unused) {
            b0.f358301d.r(null);
        }
        return f0.f319900a;
    }
}
