package wk2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u5 f392985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(u5 u5Var) {
        super(0);
        this.f392985d = u5Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f392985d.f393100i.findViewById(R.id.rb0);
        kotlin.jvm.internal.o.d(textView);
        textView.setTextSize(1, (14.0f * js4.e.g()) / 400);
        return textView;
    }
}
