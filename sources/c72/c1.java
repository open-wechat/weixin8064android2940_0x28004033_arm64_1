package c72;

import android.content.Context;
import com.tencent.mm.plugin.finder.assist.z8;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import wq4.qe0;
import wq4.ve0;
import zd2.c6;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f20022d;

    /* renamed from: e */
    public final /* synthetic */ e1 f20023e;

    /* renamed from: f */
    public final /* synthetic */ qe0 f20024f;

    /* renamed from: g */
    public final /* synthetic */ String f20025g;

    /* renamed from: h */
    public final /* synthetic */ Context f20026h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(e1 e1Var, qe0 qe0Var, String str, Context context, Continuation continuation) {
        super(2, continuation);
        this.f20023e = e1Var;
        this.f20024f = qe0Var;
        this.f20025g = str;
        this.f20026h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f20023e, this.f20024f, this.f20025g, this.f20026h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        ve0 ve0Var;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20022d;
        qe0 qe0Var = this.f20024f;
        e1 e1Var = this.f20023e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f20022d = 1;
            objA = e1.a(e1Var, qe0Var, this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        if (!((Boolean) objA).booleanValue()) {
            ah0.v.V(new b1(this.f20026h, e1Var));
        } else if (qe0Var != null) {
            StringBuilder sb6 = new StringBuilder(this.f20025g);
            LinkedList linkedList = qe0Var.f408220d;
            if (linkedList != null && (ve0Var = (ve0) ph5.n0.X(linkedList)) != null && (str = ve0Var.f412439n) != null) {
                sb6.append(str);
            }
            if ((e1Var.f20046c.length() > 0) != false) {
                sb6.append(";");
                sb6.append(e1Var.f20046c);
            }
            z8 z8Var = z8.f97262a;
            tb2.e buContext = e1Var.f20044a.getStore().getLiveRoomData();
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            kotlin.jvm.internal.o.g(buContext, "buContext");
            long integer = ((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getInteger(4);
            Integer numValueOf = Integer.valueOf(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getInteger(6));
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            z8Var.a(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0), integer, (numValueOf != null ? numValueOf.intValue() : kc.e()) - integer, ((zd2.x0) buContext.a(zd2.x0.class)).f444323w, ((c6) buContext.a(c6.class)).A3() ? 1 : 0, ((zd2.v0) buContext.a(zd2.v0.class)).X1, ((zd2.v0) buContext.a(zd2.v0.class)).W1, "", 0, 0, "anchorSticker", string);
        }
        return oh5.f0.f319900a;
    }
}
