package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f361305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f361306e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(boolean z16, View view) {
        super(0);
        this.f361305d = z16;
        this.f361306e = view;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f361305d) {
            this.f361306e.setBackground(null);
        }
        return oh5.f0.f319900a;
    }
}
