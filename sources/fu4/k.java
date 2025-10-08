package fu4;

import android.app.Activity;
import oh5.f0;
import yt4.g0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f233701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f233702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f233703f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f233704g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(h0 h0Var, g0 g0Var, di5.l lVar, Activity activity) {
        super(1);
        this.f233701d = h0Var;
        this.f233702e = g0Var;
        this.f233703f = lVar;
        this.f233704g = activity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ah0.v.V(new j(((Boolean) obj).booleanValue(), this.f233701d, this.f233702e, this.f233703f, this.f233704g));
        return f0.f319900a;
    }
}
