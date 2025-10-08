package x92;

import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f421579d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h hVar) {
        super(1);
        this.f421579d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        h hVar = this.f421579d;
        hVar.y(iIntValue);
        hVar.u();
        hVar.z(iIntValue);
        return f0.f319900a;
    }
}
