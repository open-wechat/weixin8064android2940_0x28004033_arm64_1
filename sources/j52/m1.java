package j52;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import qb2.nc;

/* loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f277099d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(v1 v1Var) {
        super(0);
        this.f277099d = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        LiveMutableData liveMutableData;
        v1 v1Var = this.f277099d;
        com.tencent.mm.sdk.platformtools.m2.j(v1Var.f277249d, "buy success, finish", null);
        tb2.e eVar = nc.E;
        if (eVar != null && (liveMutableData = ((zd2.k2) eVar.a(zd2.k2.class)).f443871n) != null) {
            liveMutableData.postValue(Boolean.FALSE);
        }
        v1Var.getActivity().finish();
        return oh5.f0.f319900a;
    }
}
