package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ci;

/* loaded from: classes3.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228288e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228287d = l5Var;
        this.f228288e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228287d;
        td2.c cVar = this.f228288e;
        return new ci((ViewGroup) l5Var.e(R.id.eyh, cVar), cVar);
    }
}
