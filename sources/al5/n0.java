package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final /* synthetic */ class n0 extends kotlin.jvm.internal.m implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f4233d = new n0();

    public n0() {
        super(3, kotlinx.coroutines.flow.k.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        return ((kotlinx.coroutines.flow.k) obj).emit(obj2, (Continuation) obj3);
    }
}
