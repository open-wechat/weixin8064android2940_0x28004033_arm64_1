package cc2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22482d;

    /* renamed from: e, reason: collision with root package name */
    public int f22483e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ boolean f22484f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t4 f22485g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f22486h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f22487i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p8 f22488m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(t4 t4Var, View view, boolean z16, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22485g = t4Var;
        this.f22486h = view;
        this.f22487i = z16;
        this.f22488m = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o4 o4Var = new o4(this.f22485g, this.f22486h, this.f22487i, this.f22488m, continuation);
        o4Var.f22484f = ((Boolean) obj).booleanValue();
        return o4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o4) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22483e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22484f;
            dc2.e.e(this.f22485g, false, 1, null);
            View view = this.f22486h;
            int i17 = (z16 && this.f22487i) ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption$addItem$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption$addItem$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            p8 p8Var = this.f22488m;
            this.f22482d = p8Var;
            this.f22484f = z16;
            this.f22483e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(8, !z16, true, new n4(z16, p8Var, new us4.n(rVar)));
            obj = rVar.i();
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
