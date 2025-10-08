package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class w0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f371434a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c1 c1Var, String str) {
        super(c1Var);
        this.f371434a = str;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        m2.j("MicroMsg.VideoCast.VideoCastController", "seek fail", null);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.VideoCast.VideoCastController", "seek to " + this.f371434a + " success", null);
    }
}
