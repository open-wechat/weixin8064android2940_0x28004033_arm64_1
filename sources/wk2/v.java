package wk2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f393115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(i0 i0Var) {
        super(0);
        this.f393115d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f393115d.f392913b.findViewById(R.id.hp7);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        return textView;
    }
}
