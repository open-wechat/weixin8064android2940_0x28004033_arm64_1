package gj3;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f247324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f247324d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f247324d.a();
        o.d(viewA);
        return viewA.findViewById(R.id.f41689gy1);
    }
}
