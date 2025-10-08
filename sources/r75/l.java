package r75;

import android.content.Context;

/* loaded from: classes11.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f343050d;

    /* renamed from: e */
    public final /* synthetic */ androidx.lifecycle.y f343051e;

    /* renamed from: f */
    public final /* synthetic */ String f343052f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, androidx.lifecycle.y yVar, String str) {
        super(0);
        this.f343050d = context;
        this.f343051e = yVar;
        this.f343052f = str;
    }

    @Override // di5.a
    public Object invoke() {
        p0 p0Var = q0.f343063a;
        if (!(p0Var.b() instanceof n)) {
            p0Var.b().b().d(this.f343050d, this.f343051e, this.f343052f);
            q0.f343070h = null;
        }
        return oh5.f0.f319900a;
    }
}
