package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.cz;
import wq4.al2;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r2 f220739e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(td2.b bVar, r2 r2Var) {
        super(0);
        this.f220738d = bVar;
        this.f220739e = r2Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220738d;
        View viewFindViewById = bVar.findViewById(R.id.f_b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new cz((ViewGroup) viewFindViewById, bVar, (al2) ((oh5.n) this.f220739e.f389179d).getValue());
    }
}
