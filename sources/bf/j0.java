package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class j0 implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f14919a;

    public j0(String str) {
        this.f14919a = str;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        m2.j("MicroMsg.MediaCastController", "seek fail", null);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.MediaCastController", "seek to " + this.f14919a + " success", null);
    }
}
