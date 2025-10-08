package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.mx;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220614e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(r2 r2Var, td2.b bVar) {
        super(0);
        this.f220613d = r2Var;
        this.f220614e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        mx mxVar = this.f220613d.B;
        if (mxVar != null) {
            return mxVar;
        }
        td2.b bVar = this.f220614e;
        View viewFindViewById = bVar.findViewById(R.id.fco);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new mx((ViewGroup) viewFindViewById, bVar);
    }
}
