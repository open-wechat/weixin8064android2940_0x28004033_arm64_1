package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;

/* loaded from: classes.dex */
public final class w5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f371253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(int i16) {
        super(1);
        this.f371253d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ILinkVoIPFlutterFeature it = (ILinkVoIPFlutterFeature) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.onSystemCallStatus(this.f371253d, v5.f371244d);
        return oh5.f0.f319900a;
    }
}
