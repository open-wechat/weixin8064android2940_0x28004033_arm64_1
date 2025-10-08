package ta0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes11.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f362764d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar) {
        super(0);
        this.f362764d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f362764d;
        l lVar = kVar.f362778e;
        if (lVar != null) {
            m2.j(kVar.d(), "delayTask:" + kVar.f362778e + ", cancel", null);
            lVar.f362779a.cancel(false);
            kVar.f362778e = null;
        }
        return f0.f319900a;
    }
}
