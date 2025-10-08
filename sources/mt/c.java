package mt;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes11.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f306536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar) {
        super(0);
        this.f306536d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f306536d;
        l lVar = kVar.f306550e;
        if (lVar != null) {
            m2.j(kVar.d(), "delayTask:" + kVar.f306550e + ", cancel", null);
            lVar.f306551a.cancel(false);
            kVar.f306550e = null;
        }
        return f0.f319900a;
    }
}
