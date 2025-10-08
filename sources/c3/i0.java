package c3;

import android.view.inputmethod.BaseInputConnection;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f19301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(p0 p0Var) {
        super(0);
        this.f19301d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new BaseInputConnection(this.f19301d.f19321a, false);
    }
}
