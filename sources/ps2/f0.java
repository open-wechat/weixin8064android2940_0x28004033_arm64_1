package ps2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;

/* loaded from: classes9.dex */
public final class f0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f330536d;

    /* renamed from: e, reason: collision with root package name */
    public String f330537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f330536d = "";
        this.f330537e = "";
    }

    public final void I3(int i16) {
        ((o10.d0) ((q10.t) n0.c(q10.t.class))).aa(this.f330536d, String.valueOf(es2.p.f223687c), "", "", 3, this.f330537e, 0L, 4L, "", i16);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        I3(1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        I3(2);
    }
}
