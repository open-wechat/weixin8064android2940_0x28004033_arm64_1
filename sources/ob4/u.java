package ob4;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar) {
        super(0);
        this.f317732d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.VLogRemuxer", "video onEncodeEnd", null);
        jm0.b bVar = this.f317732d.f317739d;
        if (bVar != null) {
            bVar.e();
        }
        this.f317732d.f317747l = true;
        this.f317732d.c();
        return f0.f319900a;
    }
}
