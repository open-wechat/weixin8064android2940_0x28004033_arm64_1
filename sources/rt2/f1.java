package rt2;

import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public final class f1 extends d implements b1 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f349435d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349435d = oh5.h.a(new e1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String I3(android.content.Context r7, int r8, int r9, int r10, java.lang.String r11, boolean r12, java.util.ArrayList r13) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rt2.f1.I3(android.content.Context, int, int, int, java.lang.String, boolean, java.util.ArrayList):java.lang.String");
    }

    @Override // rt2.b1
    public TextView P1() {
        Button button = (Button) ((oh5.n) this.f349435d).getValue();
        kotlin.jvm.internal.o.f(button, "<get-btnConfirm>(...)");
        return button;
    }
}
