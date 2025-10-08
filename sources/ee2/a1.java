package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.eh;

/* loaded from: classes3.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(td2.b bVar) {
        super(0);
        this.f220589d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220589d;
        View viewFindViewById = bVar.findViewById(R.id.ewv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new eh((ViewGroup) viewFindViewById, bVar);
    }
}
