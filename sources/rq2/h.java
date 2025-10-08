package rq2;

import com.tencent.pigeon.mm_foundation.FlutterMemInfo;

/* loaded from: classes11.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f348574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f348575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, boolean z16) {
        super(1);
        this.f348574d = oVar;
        this.f348575e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FlutterMemInfo flutterMemInfo = (FlutterMemInfo) obj;
        f0 f0Var = this.f348574d.f348589h;
        if (f0Var != null) {
            f0Var.b(new a0(f0Var, flutterMemInfo, this.f348575e));
        }
        return oh5.f0.f319900a;
    }
}
