package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;

/* loaded from: classes.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f371015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371016e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(boolean z16, boolean z17) {
        super(1);
        this.f371015d = z16;
        this.f371016e = z17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ILinkVoIPFlutterFeature it = (ILinkVoIPFlutterFeature) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.accept(this.f371015d, this.f371016e, i1.f370996d);
        return oh5.f0.f319900a;
    }
}
