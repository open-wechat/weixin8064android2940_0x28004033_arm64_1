package pl3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/* loaded from: classes9.dex */
public final class r4 extends d05.q0 implements a {

    /* renamed from: d, reason: collision with root package name */
    public final q4 f328301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328301d = new q4();
    }

    @Override // d05.d
    public d05.s0 p3() {
        return this.f328301d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f328301d = new q4();
    }
}
