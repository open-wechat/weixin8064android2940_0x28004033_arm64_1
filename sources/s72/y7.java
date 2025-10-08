package s72;

import android.content.Context;
import com.tencent.mm.R;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.bs0;

/* loaded from: classes2.dex */
public final class y7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f353502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f353503e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f353504f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(z7 z7Var, Context context, int i16, Continuation continuation) {
        super(2, continuation);
        this.f353502d = z7Var;
        this.f353503e = context;
        this.f353504f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y7(this.f353502d, this.f353503e, this.f353504f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y7 y7Var = (y7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z7 z7Var = this.f353502d;
        o4 o4Var = (o4) z7Var.A3(o4.class);
        if (o4Var != null) {
            o4Var.R3();
        }
        if (z7Var.f353527g == null) {
            Context context = this.f353503e;
            u72.m mVar = new u72.m(context);
            z7Var.f353527g = mVar;
            String string = context.getString(R.string.loe);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            mVar.f370746d = string;
            String string2 = context.getString(R.string.lof);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            mVar.f370745c = string2;
            bs0 bs0Var = z7Var.f353528h;
            LinkedList list2 = bs0Var != null ? bs0Var.getList(2) : null;
            LinkedList linkedList = mVar.f370744b;
            linkedList.clear();
            if (list2 != null) {
                linkedList.addAll(list2);
            }
            mVar.f370748f = new v7(z7Var, this.f353504f, context);
            mVar.f370747e = new w7(z7Var);
            mVar.f370749g = x7.f353489d;
            mVar.c();
        } else {
            bs0 bs0Var2 = z7Var.f353528h;
            if (bs0Var2 != null && (list = bs0Var2.getList(2)) != null) {
                u72.m mVar2 = z7Var.f353527g;
                if (mVar2 != null) {
                    mVar2.b(list);
                }
                u72.m mVar3 = z7Var.f353527g;
                if (mVar3 != null) {
                    mVar3.c();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
