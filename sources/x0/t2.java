package x0;

import j1.d5;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t2 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public int f418968e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f418969f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i2 f418970g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d5 f418971h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(i2 i2Var, d5 d5Var, Continuation continuation) {
        super(2, continuation);
        this.f418970g = i2Var;
        this.f418971h = d5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t2 t2Var = new t2(this.f418970g, this.f418971h, continuation);
        t2Var.f418969f = obj;
        return t2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t2) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l2.c calculateMouseWheelScroll;
        boolean z16;
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418968e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.c cVar = (l2.c) this.f418969f;
            this.f418969f = cVar;
            this.f418968e = 1;
            Object objA = d3.a(cVar, this);
            if (objA == aVar) {
                return aVar;
            }
            calculateMouseWheelScroll = cVar;
            obj = objA;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            calculateMouseWheelScroll = (l2.c) this.f418969f;
            ResultKt.throwOnFailure(obj);
        }
        l2.l lVar = (l2.l) obj;
        int size = lVar.f295200a.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size) {
                z16 = true;
                break;
            }
            if (!(!((l2.s) r1.get(i17)).b())) {
                z16 = false;
                break;
            }
            i17++;
        }
        if (z16) {
            long j17 = ((l2.o0) calculateMouseWheelScroll).f295222i.f295230o;
            ((a) this.f418970g).getClass();
            kotlin.jvm.internal.o.g(calculateMouseWheelScroll, "$this$calculateMouseWheelScroll");
            z1.e eVar = new z1.e(z1.e.f441007b);
            List list = lVar.f295200a;
            int size2 = list.size();
            int i18 = 0;
            while (true) {
                j16 = eVar.f441011a;
                if (i18 >= size2) {
                    break;
                }
                eVar = new z1.e(z1.e.f(j16, ((l2.s) list.get(i18)).f295245i));
                i18++;
            }
            long jG = z1.e.g(j16, -((l2.o0) calculateMouseWheelScroll).Q(64));
            m3 m3Var = (m3) this.f418971h.getValue();
            float fD = m3Var.d(jG);
            if (m3Var.f418868b) {
                fD *= -1;
            }
            if (!(m3Var.f418870d.c(fD) == 0.0f)) {
                int size3 = list.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    ((l2.s) list.get(i19)).a();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
