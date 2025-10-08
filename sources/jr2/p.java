package jr2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f283201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(k0 k0Var) {
        super(1);
        this.f283201d = k0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y64.b it = (y64.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        y64.v vVar = (y64.v) it;
        y64.c cVar = vVar.f432460c;
        long propertyLong = cVar != null ? ((y64.f0) cVar).getPropertyLong(205) : 0L;
        y64.c cVar2 = vVar.f432460c;
        int videoWidth = cVar2 != null ? ((y64.f0) cVar2).getVideoWidth() : 0;
        y64.c cVar3 = vVar.f432460c;
        int videoHeight = cVar3 != null ? ((y64.f0) cVar3).getVideoHeight() : 0;
        k0 k0Var = this.f283201d;
        m2.j(k0Var.f283171g, "setInputContentInfo, size:[" + videoWidth + ", " + videoHeight + "], rotate:" + propertyLong, null);
        k0Var.f283174m.l(videoWidth, videoHeight, (int) propertyLong);
        return oh5.f0.f319900a;
    }
}
