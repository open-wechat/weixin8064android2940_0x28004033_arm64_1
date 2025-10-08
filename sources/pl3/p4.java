package pl3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/* loaded from: classes9.dex */
public final class p4 extends d05.q0 {

    /* renamed from: d */
    public final o4 f328284d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328284d = new o4();
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        o4 o4Var = this.f328284d;
        ((kotlinx.coroutines.flow.h2) ((oh5.n) o4Var.f207368d).getValue()).e(o4Var);
    }

    @Override // d05.d
    public d05.s0 p3() {
        return this.f328284d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f328284d = new o4();
    }
}
