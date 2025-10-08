package bj;

import android.widget.FrameLayout;
import oh5.f0;

/* loaded from: classes8.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f16410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f16410d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout = this.f16410d.f16412e;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        return f0.f319900a;
    }
}
