package dz0;

/* loaded from: classes.dex */
public final class e9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f217156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f217156d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f217156d.f292771d = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterAccountPlugin", "Canceled because of " + ((Throwable) obj), null);
        return oh5.f0.f319900a;
    }
}
