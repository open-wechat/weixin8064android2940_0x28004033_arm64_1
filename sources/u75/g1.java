package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;
import java.util.List;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f370956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f370957e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f370958f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f370959g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(List list, boolean z16, String str, boolean z17) {
        super(1);
        this.f370956d = list;
        this.f370957e = z16;
        this.f370958f = str;
        this.f370959g = z17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ILinkVoIPFlutterFeature it = (ILinkVoIPFlutterFeature) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "createNew: start call", null);
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        it.createNew(strS, this.f370956d, this.f370957e, this.f370958f, z75.u.f442664a.f(), this.f370959g, f1.f370941d);
        return oh5.f0.f319900a;
    }
}
