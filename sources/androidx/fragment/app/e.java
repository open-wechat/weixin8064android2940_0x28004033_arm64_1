package androidx.fragment.app;

import android.animation.Animator;

/* loaded from: classes12.dex */
public class e implements c4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Animator f6984a;

    public e(p pVar, Animator animator) {
        this.f6984a = animator;
    }

    @Override // c4.g
    public void onCancel() {
        this.f6984a.end();
    }
}
