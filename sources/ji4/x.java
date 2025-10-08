package ji4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y f280317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar) {
        super(0);
        this.f280317d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = (View) ((oh5.n) this.f280317d.f280323i).getValue();
        if (view != null) {
            return (TextView) view.findViewById(R.id.rr2);
        }
        return null;
    }
}
