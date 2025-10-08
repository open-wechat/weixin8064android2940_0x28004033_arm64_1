package ji4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y f280291d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(y yVar) {
        super(0);
        this.f280291d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewH = this.f280291d.h();
        if (viewH != null) {
            return viewH.findViewById(R.id.rqy);
        }
        return null;
    }
}
