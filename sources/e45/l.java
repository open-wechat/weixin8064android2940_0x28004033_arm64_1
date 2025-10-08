package e45;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.chatting.dc;

/* loaded from: classes7.dex */
public final class l extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new ux4.e();
    }

    @Override // i10.i
    public String K3() {
        String strK = ((ux4.e) O3()).k();
        return strK == null ? "" : strK;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d1) d05.z.f207384a.a(activity).a(d1.class)).J3(P3(), dc.d(action.f428831b));
        return true;
    }

    @Override // i10.i, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
