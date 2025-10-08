package wm2;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f393594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f393595e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f393596f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(j0 j0Var, long j16, int i16) {
        super(1);
        this.f393594d = j0Var;
        this.f393595e = j16;
        this.f393596f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.lite.s sVar = this.f393594d.f393612i;
        int i16 = it.length() == 0 ? -1 : 0;
        if (sVar != null) {
            sVar.c(this.f393595e, this.f393596f, "{\"errCode\": " + i16 + ",\"audioUrl\": \"" + it + "\"}");
        }
        return oh5.f0.f319900a;
    }
}
