package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.kn;

/* loaded from: classes3.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210550e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(td2.a aVar, k4 k4Var) {
        super(0);
        this.f210549d = aVar;
        this.f210550e = k4Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210549d;
        View viewFindViewById = aVar.findViewById(R.id.f39);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        td2.a aVar2 = this.f210549d;
        ld2.j1 j1Var = ((zd2.v0) this.f210550e.c(zd2.v0.class)).f444149g;
        View viewFindViewById2 = aVar.findViewById(R.id.f38);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new kn((ViewGroup) viewFindViewById, aVar2, j1Var, (ViewGroup) viewFindViewById2, false, 16, null);
    }
}
