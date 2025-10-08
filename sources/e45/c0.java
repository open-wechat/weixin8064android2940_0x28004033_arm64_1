package e45;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f218507d;

    /* renamed from: e */
    public final /* synthetic */ String f218508e;

    /* renamed from: f */
    public final /* synthetic */ n0 f218509f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f218510g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(String str, n0 n0Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f218508e = str;
        this.f218509f = n0Var;
        this.f218510g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f218508e, this.f218509f, this.f218510g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f218507d;
        n0 n0Var = this.f218509f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c80.b bVar = new c80.b();
            String str = this.f218508e;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            bVar.f20637e = str;
            ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
            bVar.f20639g = new oh3.g0();
            s65.a1.f(new z(n0Var));
            a80.k kVar = (a80.k) bv4.n0.c(a80.k.class);
            this.f218507d = 1;
            obj = ((mh3.z) kVar).Pa(bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c80.c cVar = (c80.c) obj;
        s65.a1.f(new a0(n0Var));
        if (cVar.f20642a == c80.d.f20644d) {
            try {
                s65.a1.f(new b0(this.f218510g, cVar));
            } catch (Exception e16) {
                n0Var.K3();
                m2.n("MicroMsg.ForwardNoteToWeWorkUIC", e16, "record_attach_upload_xml", new Object[0]);
            }
        } else {
            n0Var.K3();
        }
        return oh5.f0.f319900a;
    }
}
