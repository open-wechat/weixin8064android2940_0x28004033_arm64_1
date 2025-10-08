package nh1;

import android.widget.Button;
import oh5.f0;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Button f311491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f311492e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Button button, boolean z16) {
        super(0);
        this.f311491d = button;
        this.f311492e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f311491d.setEnabled(this.f311492e);
        return f0.f319900a;
    }
}
