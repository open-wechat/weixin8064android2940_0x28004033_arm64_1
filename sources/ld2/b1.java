package ld2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f297563d;

    /* renamed from: e, reason: collision with root package name */
    public Object f297564e;

    /* renamed from: f, reason: collision with root package name */
    public Object f297565f;

    /* renamed from: g, reason: collision with root package name */
    public int f297566g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e1 f297567h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i1 f297568i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(e1 e1Var, i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f297567h = e1Var;
        this.f297568i = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f297567h, this.f297568i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        e1 e1Var;
        i1 i1Var;
        kotlinx.coroutines.sync.d dVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f297566g;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1Var = this.f297567h;
            kotlinx.coroutines.sync.d dVar2 = e1Var.f297604j;
            this.f297563d = dVar2;
            this.f297564e = e1Var;
            i1 i1Var2 = this.f297568i;
            this.f297565f = i1Var2;
            this.f297566g = 1;
            kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar2;
            if (kVar.b(null, this) == aVar) {
                return aVar;
            }
            i1Var = i1Var2;
            dVar = kVar;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i1Var = (i1) this.f297565f;
            e1Var = (e1) this.f297564e;
            dVar = (kotlinx.coroutines.sync.d) this.f297563d;
            ResultKt.throwOnFailure(obj);
        }
        try {
            int size = e1Var.f297603i.size();
            Map map = e1Var.f297603i;
            String str = e1Var.f297605k;
            if (size > 1000) {
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (System.currentTimeMillis() - ((i1) entry.getValue()).f297676b > 60000) {
                        it.remove();
                        com.tencent.mm.sdk.platformtools.m2.j(str, "#putOvertimeCache remove comboid=" + ((i1) entry.getValue()).f297675a + " fromNickName=" + ((i1) entry.getValue()).f297677c, null);
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("#putOvertimeCache comboid=");
            String str2 = i1Var.f297675a;
            String str3 = i1Var.f297675a;
            String str4 = i1Var.f297677c;
            sb6.append(str2);
            sb6.append(" fromNickName=");
            sb6.append(str4);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            if (str3.length() > 0) {
                if (str4.length() <= 0) {
                    z16 = false;
                }
                if (z16) {
                    map.put(str3, i1Var);
                }
            }
            ((kotlinx.coroutines.sync.k) dVar).d(null);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            ((kotlinx.coroutines.sync.k) dVar).d(null);
            throw th6;
        }
    }
}
