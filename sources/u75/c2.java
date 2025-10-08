package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f370874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(boolean z16) {
        super(1);
        this.f370874d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ILinkVoIPFlutterFeature it = (ILinkVoIPFlutterFeature) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.hangUp(this.f370874d, b2.f370855d);
        return oh5.f0.f319900a;
    }
}
