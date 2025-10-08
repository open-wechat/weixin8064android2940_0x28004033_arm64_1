package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.kn;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r2 f220668e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(td2.b bVar, r2 r2Var) {
        super(0);
        this.f220667d = bVar;
        this.f220668e = r2Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220667d;
        View viewFindViewById = bVar.findViewById(R.id.f39);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        td2.b bVar2 = this.f220667d;
        ld2.j1 j1Var = ((zd2.v0) this.f220668e.c(zd2.v0.class)).f444149g;
        View viewFindViewById2 = bVar.findViewById(R.id.f38);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new kn((ViewGroup) viewFindViewById, bVar2, j1Var, (ViewGroup) viewFindViewById2, false, 16, null);
    }
}
