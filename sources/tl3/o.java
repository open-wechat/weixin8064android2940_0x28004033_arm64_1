package tl3;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f365555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f365556e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i16, Continuation continuation) {
        super(2, continuation);
        this.f365556e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f365556e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f365555d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                yq4.d0 d0Var = new yq4.d0();
                d0Var.f438707d = 1;
                yq4.e0 e0Var = new yq4.e0();
                e0Var.f438716d = this.f365556e;
                d0Var.f438708e = e0Var;
                LinkedList linkedList = new LinkedList();
                linkedList.add(d0Var);
                bm3.i iVar = new bm3.i(linkedList);
                this.f365555d = 1;
                obj = ch0.h.a(iVar, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LinkedList linkedList2 = ((yq4.c0) obj).f438704d;
            if (linkedList2 != null) {
                yq4.a0 a0Var = (yq4.a0) linkedList2.getFirst();
                if (a0Var != null) {
                    return a0Var;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
