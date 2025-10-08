package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ul;

/* loaded from: classes3.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228112e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228111d = l5Var;
        this.f228112e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228111d;
        td2.c cVar = this.f228112e;
        return new ul((ViewGroup) l5Var.e(R.id.f2s, cVar), cVar);
    }
}
