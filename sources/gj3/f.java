package gj3;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f247323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f247323d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f247323d.a();
        o.d(viewA);
        return viewA.findViewById(R.id.gxy);
    }
}
