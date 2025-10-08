package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f360876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f360877e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(boolean z16, View view) {
        super(0);
        this.f360876d = z16;
        this.f360877e = view;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f360876d) {
            this.f360877e.setBackground(null);
        }
        return oh5.f0.f319900a;
    }
}
