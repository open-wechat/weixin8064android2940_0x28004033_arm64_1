package rq0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f348348e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(c5 c5Var, p1 p1Var, Continuation continuation) {
        super(2, continuation);
        this.f348347d = c5Var;
        this.f348348e = p1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t4(this.f348347d, this.f348348e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t4 t4Var = (t4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        sq0.e eVar = this.f348347d.f347828p0;
        boolean z16 = this.f348348e == p1.f348239m;
        View viewB = eVar.f357926c.b();
        kotlin.jvm.internal.o.f(viewB, "<get-cancel>(...)");
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJExportDialog", "showCancelButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB, "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJExportDialog", "showCancelButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
