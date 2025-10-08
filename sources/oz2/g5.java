package oz2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i5 f323320d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(i5 i5Var) {
        super(0);
        this.f323320d = i5Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f323320d.f341335i;
        if (view != null) {
            return (WxRecyclerView) view.findViewById(R.id.n9i);
        }
        return null;
    }
}
