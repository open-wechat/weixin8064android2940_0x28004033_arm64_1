package rt2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes9.dex */
public final class o1 extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).Ta(yt4.g0.f439603n);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).cb(yt4.g0.f439603n);
    }
}
