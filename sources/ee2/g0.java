package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ya;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(td2.b bVar) {
        super(0);
        this.f220619d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220619d;
        View viewFindViewById = bVar.findViewById(R.id.ffg);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        return new ya((ViewGroup) viewFindViewById, bVar);
    }
}
