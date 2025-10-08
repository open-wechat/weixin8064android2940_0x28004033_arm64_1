package s85;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ de4.t f353848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f353849f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f353850g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f353851h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f353852i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f353853m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(int i16, de4.t tVar, long j16, long j17, String str, ArrayList arrayList, boolean z16) {
        super(0);
        this.f353847d = i16;
        this.f353848e = tVar;
        this.f353849f = j16;
        this.f353850g = j17;
        this.f353851h = str;
        this.f353852i = arrayList;
        this.f353853m = z16;
    }

    @Override // di5.a
    public Object invoke() {
        s1.f353982d.l().J0(this.f353847d, this.f353848e, this.f353849f, (int) this.f353850g, this.f353851h, this.f353852i, this.f353853m);
        return Boolean.TRUE;
    }
}
