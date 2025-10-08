package ti3;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import ui3.y;
import ui3.z;

/* loaded from: classes12.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f364761d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar) {
        super(1);
        this.f364761d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        e eVar = this.f364761d;
        if (zBooleanValue) {
            z.p(eVar.f364768e, y.S, null, 2, null);
        } else {
            z.p(eVar.f364768e, y.W, null, 2, null);
        }
        return f0.f319900a;
    }
}
