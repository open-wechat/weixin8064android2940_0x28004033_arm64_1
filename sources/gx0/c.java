package gx0;

import android.widget.FrameLayout;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f256759d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(0);
        this.f256759d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout = this.f256759d.f256765e;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        return f0.f319900a;
    }
}
