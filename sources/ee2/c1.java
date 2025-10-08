package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.lj0;

/* loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220600d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(td2.b bVar) {
        super(0);
        this.f220600d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220600d;
        View viewFindViewById = bVar.findViewById(R.id.frg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new lj0((ViewGroup) viewFindViewById, bVar);
    }
}
