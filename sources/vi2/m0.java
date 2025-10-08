package vi2;

/* loaded from: classes2.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f382306d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(u0 u0Var) {
        super(2);
        this.f382306d = u0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String topic = (String) obj;
        String inputTopicStr = (String) obj2;
        kotlin.jvm.internal.o.g(topic, "topic");
        kotlin.jvm.internal.o.g(inputTopicStr, "inputTopicStr");
        this.f382306d.B3(topic, inputTopicStr);
        return oh5.f0.f319900a;
    }
}
