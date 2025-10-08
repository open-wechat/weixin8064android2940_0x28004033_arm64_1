package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ll;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(td2.b bVar) {
        super(0);
        this.f220662d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220662d;
        View viewFindViewById = bVar.findViewById(R.id.f2r);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new ll((ViewGroup) viewFindViewById, bVar);
    }
}
