package e45;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class g extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new ux4.b();
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d1) d05.z.f207384a.a(activity).a(d1.class)).L3(action);
        return true;
    }

    @Override // i10.i, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
