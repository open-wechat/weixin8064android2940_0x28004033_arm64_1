package rf1;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes14.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f344897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(0);
        this.f344897d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f344897d.a();
        o.d(viewA);
        return viewA.findViewById(R.id.gxy);
    }
}
