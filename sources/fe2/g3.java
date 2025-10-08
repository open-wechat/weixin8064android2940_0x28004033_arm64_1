package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.y60;

/* loaded from: classes3.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228094e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228093d = l5Var;
        this.f228094e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228093d;
        td2.c cVar = this.f228094e;
        return new y60((ViewGroup) l5Var.e(R.id.fkm, cVar), cVar);
    }
}
