package wm;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public final class v extends u {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // wm.u
    public t B3() {
        if (p.f393493a == null) {
            return null;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return new gx4.a((MMActivity) activity);
    }
}
