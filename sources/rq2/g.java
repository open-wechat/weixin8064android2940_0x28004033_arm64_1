package rq2;

import com.tencent.pigeon.mm_foundation.FlutterMemInfo;

/* loaded from: classes11.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f348569d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o oVar) {
        super(1);
        this.f348569d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FlutterMemInfo flutterMemInfo = (FlutterMemInfo) obj;
        f0 f0Var = this.f348569d.f348589h;
        if (f0Var != null) {
            f0Var.b(new d0(f0Var, flutterMemInfo));
        }
        return oh5.f0.f319900a;
    }
}
