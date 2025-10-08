package np0;

import com.tencent.maas.base.MJID;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313090d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f313091e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f313092f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j2 f313093g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(List list, j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f313092f = list;
        this.f313093g = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d1 d1Var = new d1(this.f313092f, this.f313093g, continuation);
        d1Var.f313091e = obj;
        return d1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313090d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f313091e;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f313092f.iterator();
            while (it.hasNext()) {
                arrayList.add(kotlinx.coroutines.l.b(x0Var, null, null, new c1(this.f313093g, (MJID) it.next(), null), 3, null));
            }
            this.f313090d = 1;
            obj = kotlinx.coroutines.h.a(arrayList, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
