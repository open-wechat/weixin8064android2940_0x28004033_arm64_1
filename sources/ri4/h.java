package ri4;

import android.widget.FrameLayout;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;

/* loaded from: classes3.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f346404d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar) {
        super(0);
        this.f346404d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        ((FrameLayout) ((n) this.f346404d.f346409f).getValue()).animate().alpha(1.0f).setDuration(200L).start();
        return f0.f319900a;
    }
}
