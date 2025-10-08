package ap;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f8331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(di5.l lVar) {
        super(0);
        this.f8331d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("requestFinderUploadHeadImg", "canceled!", null);
        di5.l lVar = this.f8331d;
        if (lVar != null) {
            lVar.invoke(null);
        }
        return oh5.f0.f319900a;
    }
}
