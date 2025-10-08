package cc2;

import android.app.Activity;
import qb2.dd;

/* loaded from: classes.dex */
public final class aa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f22074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(p8 p8Var, Activity activity) {
        super(0);
        this.f22073d = p8Var;
        this.f22074e = activity;
    }

    @Override // di5.a
    public Object invoke() {
        dd ddVarF = this.f22073d.f();
        if (ddVarF != null) {
            dd.i(ddVarF, this.f22074e, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
