package si3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q0 f356619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var) {
        super(0);
        this.f356619d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) ((View) ((oh5.n) this.f356619d.f356621d).getValue()).findViewById(R.id.jma);
    }
}
