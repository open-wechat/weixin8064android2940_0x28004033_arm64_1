package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;

/* loaded from: classes.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j2 f371017d = new j2();

    public j2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ILinkVoIPFlutterFeature it = (ILinkVoIPFlutterFeature) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "onSwipeBack: start call", null);
        it.onSwipeBack(i2.f370997d);
        return oh5.f0.f319900a;
    }
}
