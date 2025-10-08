package i72;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.dt1;
import wq4.ns0;

/* loaded from: classes.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f267920d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r3(this.f267920d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r3 r3Var = (r3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        dt1 dt1Var = (dt1) ((m82.i) this.f267920d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j("VoiceRoomController", "modifyCityShow success", null);
        LinkedList list = dt1Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getRet_list(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = false;
            if (((ns0) next).getInteger(0) == 21) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        ns0 ns0Var = (ns0) next;
        if (ns0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("VoiceRoomController", "modifyCityShow result: " + ns0Var.getInteger(1) + " msg: " + ns0Var.getString(2), null);
        }
        return oh5.f0.f319900a;
    }
}
