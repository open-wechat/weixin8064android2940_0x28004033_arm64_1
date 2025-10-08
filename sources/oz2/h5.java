package oz2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i5 f323327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(i5 i5Var) {
        super(0);
        this.f323327d = i5Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f323327d.f341335i;
        if (view != null) {
            return (TextView) view.findViewById(R.id.odf);
        }
        return null;
    }
}
