package qe2;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f336219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v0 v0Var) {
        super(0);
        this.f336219d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f336219d.findViewById(R.id.dkh);
        h12.f fVar = h12.f.f257991a;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 14.0f, 0.0f, 8, null);
        return textView;
    }
}
