package j72;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hb4;
import wq4.ws1;
import y62.ok;
import y62.wk;
import zd2.r4;

/* loaded from: classes3.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hb4 f278185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o1 f278186f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(hb4 hb4Var, o1 o1Var, Continuation continuation) {
        super(2, continuation);
        this.f278185e = hb4Var;
        this.f278186f = o1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f278185e, this.f278186f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objD3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278184d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        o1 o1Var = this.f278186f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hb4 hb4Var = this.f278185e;
            if (hb4Var == null || (str = hb4Var.f400713m) == null) {
                str = "";
            }
            r4 r4Var = (r4) o1Var.f278289b.business(r4.class);
            Context context = o1Var.f278288a.getContext();
            this.f278184d = 1;
            objD3 = r4Var.D3(str, context, true, this);
            if (objD3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
            objD3 = obj;
        }
        ws1 ws1Var = (ws1) objD3;
        if (ws1Var == null) {
            return f0Var;
        }
        View view = o1Var.f278288a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$4$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$4$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        wk wkVar = (wk) o1Var.f278289b.controller(wk.class);
        if (wkVar != null) {
            ok okVar = ok.f431423e;
            e1 e1Var = new e1(o1Var);
            this.f278184d = 2;
            if (wkVar.P3(okVar, ws1Var, false, false, e1Var, this) == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
