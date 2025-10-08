package pn2;

import android.view.View;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f329041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f329042e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z16, View view) {
        super(0);
        this.f329041d = z16;
        this.f329042e = view;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f329041d) {
            View view = this.f329042e;
            view.post(new n(view));
        }
        return oh5.f0.f319900a;
    }
}
