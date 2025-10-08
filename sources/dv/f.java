package dv;

import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.pigeon.biz.BizImageSelectInfo;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f216196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f216197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f216198f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h0 h0Var, di5.l lVar, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f216196d = h0Var;
        this.f216197e = lVar;
        this.f216198f = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f216196d, this.f216197e, this.f216198f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r3 r3Var = (r3) this.f216196d.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f216197e.invoke(new BizImageSelectInfo(this.f216198f, null, null, null, 14, null));
        return f0.f319900a;
    }
}
