package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ma;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220588d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(td2.b bVar) {
        super(0);
        this.f220588d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220588d;
        View viewFindViewById = bVar.findViewById(R.id.f41117eo0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new ma((ViewGroup) viewFindViewById, bVar);
    }
}
