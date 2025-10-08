package fl0;

import com.tencent.mm.matrix.battery.AccNetworkStats;

/* loaded from: classes11.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccNetworkStats f231094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccNetworkStats f231095e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AccNetworkStats accNetworkStats, AccNetworkStats accNetworkStats2) {
        super(0);
        this.f231094d = accNetworkStats;
        this.f231095e = accNetworkStats2;
    }

    @Override // di5.a
    public Object invoke() {
        this.f231094d.merge(this.f231095e);
        return oh5.f0.f319900a;
    }
}
