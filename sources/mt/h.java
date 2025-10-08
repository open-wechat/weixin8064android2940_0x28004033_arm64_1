package mt;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes11.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f306541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar) {
        super(0);
        this.f306541d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f306541d;
        m2.j(kVar.d(), "doReleaseCallback", null);
        kVar.f306548c.invoke();
        return f0.f319900a;
    }
}
