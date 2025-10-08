package wk2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f392934d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View view) {
        super(0);
        this.f392934d = view;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f392934d.findViewById(R.id.tpt);
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(viewFindViewById);
        h12.f.n(fVar, viewFindViewById, true, false, false, 6, null);
        return viewFindViewById;
    }
}
