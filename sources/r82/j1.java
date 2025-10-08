package r82;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.sq1;

/* loaded from: classes3.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f343231e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(o2 o2Var, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f343230d = o2Var;
        this.f343231e = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f343230d, this.f343231e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j1 j1Var = (j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o2 o2Var = this.f343230d;
        ae2.g gVarE4 = o2Var.e4();
        LinkedList list = this.f343231e;
        kotlin.jvm.internal.o.f(list, "$list");
        if (!gVarE4.A3(list)) {
            kotlin.jvm.internal.o.f(list, "$list");
            Iterator it = list.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b(((sq1) it.next()).f410103r, o2Var.V3().k5())) {
                    break;
                }
                i16++;
            }
            if (i16 > 0) {
                Context context = a3.f181960a;
                u7.makeText(context, context.getResources().getString(R.string.mjn, new Integer(i16)), 0).show();
            }
        }
        return oh5.f0.f319900a;
    }
}
