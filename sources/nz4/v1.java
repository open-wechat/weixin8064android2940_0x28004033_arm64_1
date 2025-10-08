package nz4;

import android.widget.Button;

/* loaded from: classes3.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Button f315770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Button f315771e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Button button, Button button2) {
        super(0);
        this.f315770d = button;
        this.f315771e = button2;
    }

    @Override // di5.a
    public Object invoke() {
        this.f315770d.setEnabled(true);
        this.f315771e.setEnabled(true);
        return oh5.f0.f319900a;
    }
}
