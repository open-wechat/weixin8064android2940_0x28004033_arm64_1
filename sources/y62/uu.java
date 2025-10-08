package y62;

import android.view.View;

/* loaded from: classes.dex */
public final class uu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xu f431936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu(xu xuVar) {
        super(0);
        this.f431936d = xuVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("checkAutoShow moreActionBtn:");
        xu xuVar = this.f431936d;
        View view = xuVar.f432195n;
        sb6.append(view != null ? view.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MoreActionController", sb6.toString(), null);
        View view2 = xuVar.f432195n;
        if (view2 != null) {
            view2.performClick();
        }
        return oh5.f0.f319900a;
    }
}
