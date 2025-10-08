package ee2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ri;
import com.tencent.mm.plugin.finder.live.plugin.rk;

/* loaded from: classes3.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220633e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(r2 r2Var, td2.b bVar) {
        super(0);
        this.f220632d = r2Var;
        this.f220633e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        r2 r2Var = this.f220632d;
        td2.b bVar = this.f220633e;
        return new rk((ViewGroup) r2.f(r2Var, R.id.f1i, bVar), bVar, ri.f108112e);
    }
}
