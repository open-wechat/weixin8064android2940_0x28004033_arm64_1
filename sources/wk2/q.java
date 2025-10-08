package wk2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f393041d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(i0 i0Var) {
        super(0);
        this.f393041d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f393041d.f392913b.findViewById(R.id.ew8);
        kotlin.jvm.internal.o.d(textView);
        textView.setTextSize(1, (14.0f * js4.e.g()) / 400);
        return textView;
    }
}
