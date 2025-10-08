package ta0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes11.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f362769d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar) {
        super(0);
        this.f362769d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f362769d;
        m2.j(kVar.d(), "doReleaseCallback", null);
        kVar.f362776c.invoke();
        return f0.f319900a;
    }
}
