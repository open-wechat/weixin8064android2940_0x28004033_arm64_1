package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.cz;
import wq4.al2;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(td2.a aVar, k4 k4Var) {
        super(0);
        this.f210494d = aVar;
        this.f210495e = k4Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210494d;
        View viewFindViewById = aVar.findViewById(R.id.f_b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new cz((ViewGroup) viewFindViewById, aVar, (al2) ((oh5.n) this.f210495e.f389173d).getValue());
    }
}
