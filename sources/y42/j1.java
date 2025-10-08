package y42;

import android.view.View;

/* loaded from: classes6.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f429583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f429584e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(boolean z16, View view) {
        super(0);
        this.f429583d = z16;
        this.f429584e = view;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f429583d) {
            this.f429584e.setBackground(null);
        }
        return oh5.f0.f319900a;
    }
}
