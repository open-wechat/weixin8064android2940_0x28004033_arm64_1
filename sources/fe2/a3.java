package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228021e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228020d = l5Var;
        this.f228021e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228020d;
        n62.h hVar = l5Var.A;
        if (hVar != null) {
            return hVar;
        }
        td2.c cVar = this.f228021e;
        return new n62.h((ViewGroup) l5Var.e(R.id.euu, cVar), cVar);
    }
}
