package gk2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f247892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f247893e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f247894f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MMFragmentActivity mMFragmentActivity, e eVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f247892d = mMFragmentActivity;
        this.f247893e = eVar;
        this.f247894f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f247892d, this.f247893e, this.f247894f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MMFragmentActivity mMFragmentActivity = this.f247892d;
        int taskId = mMFragmentActivity.getTaskId();
        Integer num = new Integer(taskId);
        e eVar = this.f247893e;
        eVar.f247897b.put(new Integer(this.f247894f), num);
        eVar.getClass();
        if (o.b(mMFragmentActivity.getClass().getSimpleName(), "FinderHomeAffinityUI")) {
            eVar.f247900e = taskId;
        }
        m2.j("FinderJumpDataManager", "[getTaskIdAsync] taskId=" + taskId + ", finderTaskId=" + eVar.f247900e, null);
        return f0.f319900a;
    }
}
