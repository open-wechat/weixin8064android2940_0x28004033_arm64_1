package wk2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f393089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(i0 i0Var) {
        super(0);
        this.f393089d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f393089d.f392913b.findViewById(R.id.ew9);
        kotlin.jvm.internal.o.d(textView);
        textView.setTextSize(1, (14.0f * js4.e.g()) / 400);
        return textView;
    }
}
