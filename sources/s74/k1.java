package s74;

import com.tencent.mm.sdk.platformtools.w1;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f353620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f353621e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(String str, w1 w1Var) {
        super(1);
        this.f353620d = str;
        this.f353621e = w1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qa0.z zVar = (qa0.z) obj;
        String str = this.f353620d;
        ah0.v.V(new j1(zVar, str));
        HashMap map = m1.f353628a;
        ((rd5.t0) rd5.t0.f344539d).h(new g1(str, zVar, this.f353621e), "MicroMsg.TingPickImageColorManager");
        return oh5.f0.f319900a;
    }
}
