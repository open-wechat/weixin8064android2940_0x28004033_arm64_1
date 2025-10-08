package aa2;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f2030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(q0 q0Var) {
        super(2);
        this.f2030d = q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        String text = (String) obj2;
        kotlin.jvm.internal.o.g(text, "text");
        this.f2030d.V(iIntValue, text);
        com.tencent.mm.plugin.finder.live.widget.d0.J(this.f2030d, null, false, 0, 7, null);
        return oh5.f0.f319900a;
    }
}
