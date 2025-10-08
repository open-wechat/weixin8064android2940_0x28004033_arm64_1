package tl3;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f365552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f365553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f365554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(long j16, String str, Continuation continuation) {
        super(2, continuation);
        this.f365553e = j16;
        this.f365554f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f365553e, this.f365554f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f365552d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                yq4.d0 d0Var = new yq4.d0();
                d0Var.f438707d = 2;
                yq4.f fVar = new yq4.f();
                long j16 = this.f365553e;
                String str = this.f365554f;
                fVar.f438718d = j16;
                fVar.f438719e = str;
                d0Var.f438709f = fVar;
                LinkedList linkedList = new LinkedList();
                linkedList.add(d0Var);
                bm3.i iVar = new bm3.i(linkedList);
                this.f365552d = 1;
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
                return (yq4.a0) linkedList2.getFirst();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
