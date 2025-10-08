package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.q80;

/* loaded from: classes3.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228357e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228356d = l5Var;
        this.f228357e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228356d;
        td2.c cVar = this.f228357e;
        return new q80((ViewGroup) l5Var.e(R.id.fml, cVar), cVar, l5Var.f389185e);
    }
}
