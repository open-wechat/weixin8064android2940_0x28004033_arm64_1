package a5;

import java.lang.reflect.InvocationTargetException;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final /* synthetic */ class h extends kotlin.jvm.internal.m implements di5.p {
    public h(i iVar) {
        super(2, iVar, i.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objP = ((zk5.o) ((i) this.receiver).f1065a).p((q) obj, (Continuation) obj2);
        return objP == uh5.a.f373049d ? objP : oh5.f0.f319900a;
    }
}
