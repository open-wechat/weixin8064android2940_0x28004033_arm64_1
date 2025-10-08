package k82;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(e1 e1Var) {
        super(0);
        this.f287254d = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        e1 e1Var = this.f287254d;
        TextView textView = (TextView) e1Var.f287138e.findViewById(R.id.cou);
        textView.setOnClickListener(new v0(e1Var, textView));
        return textView;
    }
}
