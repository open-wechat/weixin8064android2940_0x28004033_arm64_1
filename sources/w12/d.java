package w12;

import kotlin.jvm.internal.q;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f388325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f388326e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f388327f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ws3 f388328g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(long j16, String str, long j17, ws3 ws3Var) {
        super(0);
        this.f388325d = j16;
        this.f388326e = str;
        this.f388327f = j17;
        this.f388328g = ws3Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new c22.b(this.f388325d, this.f388326e, Long.valueOf(this.f388327f), this.f388328g);
    }
}
