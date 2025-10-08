package ba2;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar) {
        super(1);
        this.f13854d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        v vVar = this.f13854d;
        vVar.G(vVar.f13873u, false);
        vVar.f13872t = iIntValue;
        vVar.H();
        vVar.C();
        return oh5.f0.f319900a;
    }
}
