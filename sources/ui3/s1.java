package ui3;

/* loaded from: classes13.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dn0.j f373191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(dn0.j jVar) {
        super(1);
        this.f373191d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordPluginLayout", "startPreview finish:" + ((Boolean) obj).booleanValue(), null);
        if (ei3.t.f221692e) {
            ei3.t.a(this.f373191d.f215043b.w(true));
        }
        return oh5.f0.f319900a;
    }
}
