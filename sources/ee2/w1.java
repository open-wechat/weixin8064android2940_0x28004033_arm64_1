package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(td2.b bVar) {
        super(0);
        this.f220737d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220737d;
        View viewFindViewById = bVar.findViewById(R.id.f41245f85);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new re2.f((ViewGroup) viewFindViewById, bVar);
    }
}
