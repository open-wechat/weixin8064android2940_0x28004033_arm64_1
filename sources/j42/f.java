package j42;

import android.app.Activity;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f276619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Activity activity) {
        super(0);
        this.f276619d = activity;
    }

    @Override // di5.a
    public Object invoke() {
        Activity activity = this.f276619d;
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            activity.finish();
        }
        return oh5.f0.f319900a;
    }
}
