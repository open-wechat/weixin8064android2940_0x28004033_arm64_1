package e45;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class t0 extends ob3.a {
    static {
        new s0(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 != -1) {
            ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
        }
    }
}
