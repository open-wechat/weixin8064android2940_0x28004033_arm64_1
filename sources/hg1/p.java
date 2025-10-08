package hg1;

import gf5.l1;
import java.util.LinkedList;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import rg0.j1;
import vn.w0;

/* loaded from: classes8.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f261406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f261407f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f261408g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Consumer f261409h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(LinkedList linkedList, String str, String str2, Consumer consumer, Continuation continuation) {
        super(2, continuation);
        this.f261406e = linkedList;
        this.f261407f = str;
        this.f261408g = str2;
        this.f261409h = consumer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f261406e, this.f261407f, this.f261408g, this.f261409h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261405d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z zVar = z.f261454a;
            this.f261405d = 1;
            l1 l1Var = new l1();
            LinkedList linkedList = this.f261406e;
            l1Var.f241810d = linkedList.size();
            boolean[] zArr = l1Var.f241818o;
            zArr[2] = true;
            l1Var.f241811e = linkedList;
            zArr[3] = true;
            l1Var.f241812f = w0.m();
            zArr[4] = true;
            l1Var.f241813g = j1.b().k();
            zArr[5] = true;
            l1Var.f241814h = 2;
            zArr[6] = true;
            l1Var.f241815i = 0L;
            zArr[7] = true;
            l1Var.f241816m = this.f261407f;
            zArr[8] = true;
            l1Var.f241817n = this.f261408g;
            zArr[9] = true;
            byte[] bArr = zf1.f.f444531h;
            kotlin.jvm.internal.o.f(bArr, "getBackupAuthKey(...)");
            obj = zVar.c(l1Var, bArr, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        o oVar = new o(this.f261409h, (j) obj, null);
        this.f261405d = 2;
        if (kotlinx.coroutines.l.g(f3Var, oVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
