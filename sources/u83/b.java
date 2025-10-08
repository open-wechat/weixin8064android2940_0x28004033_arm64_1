package u83;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b f371482d = new b();

    public b() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Animator it = (Animator) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MultiTaskAnimHelper", "actionBarTitle doFadeInAnim onAnimationEnd", null);
        it.removeAllListeners();
        return f0.f319900a;
    }
}
