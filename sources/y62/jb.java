package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pg1;

/* loaded from: classes3.dex */
public final class jb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pg1 f431005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ub f431006f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(pg1 pg1Var, ub ubVar, Continuation continuation) {
        super(2, continuation);
        this.f431005e = pg1Var;
        this.f431006f = ubVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jb(this.f431005e, this.f431006f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((jb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431004d;
        pg1 pg1Var = this.f431005e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = "beginDownload url: " + pg1Var.getString(2);
            int i17 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", str2, null);
            if (x52.nl.f420402a.a(s65.x5.f352701u1)) {
                yi.j jVarB = pe2.d.f326752a.b();
                String string = pg1Var.getString(2);
                str = string != null ? string : "";
                this.f431004d = 1;
                obj = ((cy0.m) jVarB).j(str, "LiveButtonChangeController", this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                yi.j jVarB2 = pe2.d.f326752a.b();
                String string2 = pg1Var.getString(2);
                str = string2 != null ? string2 : "";
                this.f431004d = 2;
                obj = ((cy0.m) jVarB2).h(str, "LiveButtonChangeController", this);
                if (obj == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                if (i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str3 = "download url: " + pg1Var.getString(2) + ", delay: " + pg1Var.getInteger(3) + ", canPlayTime: " + (pg1Var.getInteger(3) + nt0.kc.c());
                int i18 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", str3, null);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (obj != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            ib ibVar = new ib(this.f431006f, pg1Var, obj, null);
            this.f431004d = 3;
            if (kotlinx.coroutines.l.g(f3Var, ibVar, this) == aVar) {
                return aVar;
            }
            String str32 = "download url: " + pg1Var.getString(2) + ", delay: " + pg1Var.getInteger(3) + ", canPlayTime: " + (pg1Var.getInteger(3) + nt0.kc.c());
            int i182 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", str32, null);
        }
        return oh5.f0.f319900a;
    }
}
