package y22;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class o extends b22.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // b22.n, b22.q
    public void C3(int i16, String str) {
        FrameLayout frameLayoutJ3 = J3();
        if (frameLayoutJ3 == null) {
            return;
        }
        frameLayoutJ3.setVisibility(8);
    }
}
