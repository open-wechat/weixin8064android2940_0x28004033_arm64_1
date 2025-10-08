package ja2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f278909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(h0 h0Var) {
        super(0);
        this.f278909d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ha2.c cVar = this.f278909d.F;
        cVar.getClass();
        m2.j("FinderLiveMicAnchorAutoPlayManager", "release manager", null);
        cVar.f260236b.U0(cVar.f260244j);
        m2.j("FinderLiveMicAnchorAutoPlayManager", "stopAllPreviewView", null);
        cVar.e(cVar.f260238d, true);
        cVar.e(cVar.f260240f, true);
        cVar.f260243i = false;
        return oh5.f0.f319900a;
    }
}
