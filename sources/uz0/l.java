package uz0;

import com.tencent.mm.plugin.account.gatewayreg.GetMobileReqData;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.hc4;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f376989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f376990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ GetMobileReqData f376992g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ hc4 f376993h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(LinkedList linkedList, String str, GetMobileReqData getMobileReqData, hc4 hc4Var, Continuation continuation) {
        super(2, continuation);
        this.f376990e = linkedList;
        this.f376991f = str;
        this.f376992g = getMobileReqData;
        this.f376993h = hc4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f376990e, this.f376991f, this.f376992g, this.f376993h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376989d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar = d.f376965a;
            LinkedList linkedList = this.f376990e;
            String str = this.f376991f;
            GetMobileReqData getMobileReqData = this.f376992g;
            hc4 hc4Var = this.f376993h;
            this.f376989d = 1;
            obj = dVar.a(linkedList, str, getMobileReqData, hc4Var, this);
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
