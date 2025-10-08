package ls0;

import com.tencent.maas.camstudio.MJCamFilterDesc;

/* loaded from: classes15.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamFilterDesc f299982e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(f2 f2Var, MJCamFilterDesc mJCamFilterDesc) {
        super(1);
        this.f299981d = f2Var;
        this.f299982e = mJCamFilterDesc;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f299981d.f299566d.L(this.f299982e, new i1(it));
        return oh5.f0.f319900a;
    }
}
