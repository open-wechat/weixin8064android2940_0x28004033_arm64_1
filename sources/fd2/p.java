package fd2;

import android.content.Context;
import j11.w0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f227896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f227897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f227898f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, w0 w0Var, Context context) {
        super(0);
        this.f227896d = uVar;
        this.f227897e = w0Var;
        this.f227898f = context;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f227896d;
        uVar.l(new o(uVar, this.f227897e, this.f227898f));
        return f0.f319900a;
    }
}
