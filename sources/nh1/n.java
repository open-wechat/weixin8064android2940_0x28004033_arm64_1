package nh1;

import android.widget.Button;
import oh5.f0;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Button f311483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f311484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Button button, boolean z16) {
        super(0);
        this.f311483d = button;
        this.f311484e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f311483d.setEnabled(this.f311484e);
        return f0.f319900a;
    }
}
