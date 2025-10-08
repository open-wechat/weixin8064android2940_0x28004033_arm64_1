package fu4;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.z;
import oh5.f0;
import yt4.g0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f233705d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f233706e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f233707f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f233708g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Activity activity, h0 h0Var, g0 g0Var, di5.l lVar) {
        super(0);
        this.f233705d = activity;
        this.f233706e = h0Var;
        this.f233707f = g0Var;
        this.f233708g = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = t.f233727a;
        Activity activity = this.f233705d;
        h0 h0Var = this.f233706e;
        g0 g0Var = this.f233707f;
        di5.l lVar = this.f233708g;
        oh5.l lVarH = tVar.h(activity, h0Var, g0Var, new k(h0Var, g0Var, lVar, activity), null, null);
        if (((Boolean) lVarH.f319907d).booleanValue() || ((Boolean) lVarH.f319908e).booleanValue()) {
            eu4.h.b(eu4.h.f224079a, 201L, Long.valueOf(this.f233706e.f439633e), Long.valueOf(this.f233707f.f439617e), null, 8, null);
            String str = z.f182616a;
        } else if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return f0.f319900a;
    }
}
