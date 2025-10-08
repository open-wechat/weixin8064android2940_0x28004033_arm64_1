package uk2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373808d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(h1 h1Var) {
        super(0);
        this.f373808d = h1Var;
    }

    @Override // di5.a
    public Object invoke() {
        h1 h1Var = this.f373808d;
        TextView textView = (TextView) h1Var.f373696d.findViewById(R.id.flu);
        textView.setOnClickListener(h1Var);
        return textView;
    }
}
