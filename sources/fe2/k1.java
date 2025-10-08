package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.wc;

/* loaded from: classes3.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228131e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228130d = l5Var;
        this.f228131e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228130d;
        wc wcVar = l5Var.T0;
        return wcVar == null ? new wc((ViewGroup) l5Var.e(R.id.euo, this.f228131e), this.f228131e, null, 4, null) : wcVar;
    }
}
