package u64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f370302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(r rVar) {
        super(0);
        this.f370302d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f370302d.f370352g, "invoke first frame callback, pts:" + this.f370302d.f370362q, null);
        di5.a aVar = this.f370302d.f370349d;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f370302d.f370349d = null;
        return oh5.f0.f319900a;
    }
}
