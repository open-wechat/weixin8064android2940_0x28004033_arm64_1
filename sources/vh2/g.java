package vh2;

import android.app.Activity;
import com.tencent.mm.ui.MMActivity;
import fi2.p0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import qb2.xc;

/* loaded from: classes9.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f381775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f381775d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f381775d;
        Activity activity = hVar.f381776a;
        o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        e eVar = hVar.f381785j;
        xc xcVar = hVar.f381781f;
        return new p0(mMActivity, eVar, 0.0f, xcVar != null ? xcVar.f335140g : 0, xcVar != null ? xcVar.f335141h : 0, 4, null);
    }
}
