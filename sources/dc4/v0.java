package dc4;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f210094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(a1 a1Var) {
        super(0);
        this.f210094d = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) ((ViewGroup) ((oh5.n) this.f210094d.f209974h).getValue()).findViewById(R.id.p4p);
    }
}
