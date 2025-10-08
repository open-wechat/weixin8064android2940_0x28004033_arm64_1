package us0;

import android.app.Activity;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r f375328d = new r();

    public r() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity = obj instanceof Activity ? (Activity) obj : null;
        if (activity != null) {
            activity.finish();
        }
        return oh5.f0.f319900a;
    }
}
