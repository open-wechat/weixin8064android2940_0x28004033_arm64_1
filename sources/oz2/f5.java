package oz2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i5 f323310d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(i5 i5Var) {
        super(0);
        this.f323310d = i5Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f323310d.f341335i;
        if (view != null) {
            return view.findViewById(R.id.n9j);
        }
        return null;
    }
}
