package u73;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final /* synthetic */ class e extends kotlin.jvm.internal.m implements di5.l {
    public e(Object obj) {
        super(1, obj, f.class, "run", "run(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((f) this.receiver).a((Continuation) obj);
    }
}
