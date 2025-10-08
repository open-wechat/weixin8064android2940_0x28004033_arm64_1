package qb2;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(e4 e4Var) {
        super(0);
        this.f334281d = e4Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context contextJ = this.f334281d.J();
        Activity activity = contextJ instanceof Activity ? (Activity) contextJ : null;
        if (activity != null) {
            activity.finish();
        }
        return oh5.f0.f319900a;
    }
}
