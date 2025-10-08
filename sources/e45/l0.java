package e45;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f218540d;

    /* renamed from: e */
    public final /* synthetic */ String f218541e;

    /* renamed from: f */
    public final /* synthetic */ List f218542f;

    /* renamed from: g */
    public final /* synthetic */ n0 f218543g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f218544h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(String str, List list, n0 n0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f218541e = str;
        this.f218542f = list;
        this.f218543g = n0Var;
        this.f218544h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f218541e, this.f218542f, this.f218543g, this.f218544h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rn0.q qVarU;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f218540d;
        n0 n0Var = this.f218543g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c80.b bVar = new c80.b();
            String str = this.f218541e;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            bVar.f20637e = str;
            ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
            bVar.f20639g = new oh3.g0();
            s65.a1.f(new i0(n0Var));
            a80.k kVar = (a80.k) bv4.n0.c(a80.k.class);
            this.f218540d = 1;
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
        s65.a1.f(new j0(n0Var));
        if (cVar.f20642a == c80.d.f20644d) {
            try {
                List<String> list = this.f218542f;
                if (list != null) {
                    for (String str2 : list) {
                        String str3 = cVar.f20643b;
                        n0Var.getClass();
                        if (!x8.K0(str3) && !x8.K0(str2) && (qVarU = rn0.q.u(str3)) != null) {
                            ((ww.w0) rn0.d1.a()).aa(qVarU, qVarU.f347415d, qVarU.G, str2, "", null, true);
                        }
                    }
                }
                s65.a1.f(new k0(this.f218544h));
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
