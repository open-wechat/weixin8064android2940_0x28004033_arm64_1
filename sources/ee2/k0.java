package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.pb0;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(td2.b bVar) {
        super(0);
        this.f220644d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220644d;
        View viewFindViewById = bVar.findViewById(R.id.fnu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new pb0((ViewGroup) viewFindViewById, bVar);
    }
}
