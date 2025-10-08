package w64;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f389425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(g gVar) {
        super(0);
        this.f389425d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f389425d;
        gVar.release();
        m2.j("MicroMsg.TPFlexiblePlayerManager", "[" + gVar.hashCode() + "]Player instance has been released", null);
        return f0.f319900a;
    }
}
