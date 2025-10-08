package b43;

import android.widget.FrameLayout;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f11919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f11920e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, boolean z16) {
        super(0);
        this.f11919d = zVar;
        this.f11920e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f11919d;
        boolean z16 = this.f11920e;
        zVar.f11933i = z16;
        if (z16) {
            FrameLayout frameLayout = zVar.f11929e;
            if (frameLayout != null) {
                zVar.d(frameLayout);
            }
        } else {
            zVar.b();
        }
        return oh5.f0.f319900a;
    }
}
