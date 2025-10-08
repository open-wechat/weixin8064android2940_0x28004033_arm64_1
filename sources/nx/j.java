package nx;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.k40;
import gf5.u5;
import gf5.x5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ox.o1;
import wq4.xd0;

/* loaded from: classes8.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f314958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd0 f314959e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f314960f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(xd0 xd0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f314959e = xd0Var;
        this.f314960f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f314959e, this.f314960f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f314958d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o1 o1Var = (o1) bv4.n0.c(o1.class);
            k40 k40Var = new k40();
            xd0 xd0Var = this.f314959e;
            k40Var.c(d8.b(xd0Var.f414220f));
            String str = xd0Var.f414222h;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            k40Var.f241527i = str;
            boolean[] zArr = k40Var.f241529n;
            zArr[6] = true;
            k40Var.f241526h = this.f314960f;
            zArr[5] = true;
            if (!x8.K0(xd0Var.f414221g)) {
                x5 x5Var = new x5();
                try {
                    x5Var.parseFrom(Base64.decode(xd0Var.f414221g, 0));
                    u5 u5VarD = x5Var.d();
                    k40Var.f241525g = u5VarD != null ? u5VarD.getPath() : null;
                    zArr[4] = true;
                } catch (Exception unused) {
                }
            }
            this.f314958d = 1;
            if (((l) o1Var).Ta(k40Var, 6, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
