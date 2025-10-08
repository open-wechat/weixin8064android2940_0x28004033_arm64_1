package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(td2.b bVar) {
        super(0);
        this.f220650d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220650d;
        View viewFindViewById = bVar.findViewById(R.id.f86);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new se2.n((ViewGroup) viewFindViewById, bVar);
    }
}
