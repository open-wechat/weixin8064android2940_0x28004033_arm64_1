package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;

/* loaded from: classes.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f371113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371114e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f371115f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f371116g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(byte[] bArr, boolean z16, int i16, boolean z17) {
        super(1);
        this.f371113d = bArr;
        this.f371114e = z16;
        this.f371115f = i16;
        this.f371116g = z17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ILinkVoIPFlutterFeature it = (ILinkVoIPFlutterFeature) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("receiveNotify: start call ");
        byte[] bArr = this.f371113d;
        sb6.append(bArr.length);
        sb6.append(", cancel ");
        boolean z16 = this.f371114e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", sb6.toString(), null);
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        it.receiveNotify(strS, this.f371113d, this.f371114e, this.f371115f, z75.u.f442664a.f(), this.f371116g, new o2(it, bArr, z16));
        return oh5.f0.f319900a;
    }
}
