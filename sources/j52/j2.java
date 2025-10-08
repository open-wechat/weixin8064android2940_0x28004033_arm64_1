package j52;

import android.content.Context;

/* loaded from: classes.dex */
public final class j2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us4.n f277053a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f277054b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f277055c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f277056d;

    public j2(us4.n nVar, Context context, boolean z16, s3 s3Var) {
        this.f277053a = nVar;
        this.f277054b = context;
        this.f277055c = z16;
        this.f277056d = s3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ah0.v.V(new i2(this.f277053a, (com.tencent.mm.modelbase.f) obj, this.f277054b, this.f277055c, this.f277056d));
        return oh5.f0.f319900a;
    }
}
