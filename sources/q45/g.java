package q45;

import android.animation.Animator;
import android.view.View;
import kotlin.jvm.internal.i;
import oh5.n;

/* loaded from: classes12.dex */
public abstract class g {

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f333117b = oh5.h.a(f.f333116d);

    /* renamed from: a, reason: collision with root package name */
    public final long f333118a;

    public g(long j16, int i16, i iVar) {
        this.f333118a = (i16 & 1) != 0 ? ((Boolean) ((n) f333117b).getValue()).booleanValue() ? 1500L : 300L : j16;
    }

    public abstract Animator a(View view, int i16, int i17, h hVar);
}
