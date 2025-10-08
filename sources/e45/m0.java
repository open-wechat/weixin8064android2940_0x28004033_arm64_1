package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f218545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var) {
        super(0);
        this.f218545d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f218545d;
        AppCompatActivity activity = n0Var.getActivity();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(activity);
        b4Var.f198353c = n0Var.getString(R.string.h0a);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.e();
        return oh5.f0.f319900a;
    }
}
