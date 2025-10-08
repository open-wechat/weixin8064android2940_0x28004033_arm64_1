package uk2;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(h1 h1Var) {
        super(0);
        this.f373820d = h1Var;
    }

    @Override // di5.a
    public Object invoke() {
        h1 h1Var = this.f373820d;
        Iterator it = ((ArrayList) h1Var.f373706p0).iterator();
        while (it.hasNext()) {
            h1.a(h1Var, (View) it.next(), false);
        }
        h1Var.U = null;
        return oh5.f0.f319900a;
    }
}
