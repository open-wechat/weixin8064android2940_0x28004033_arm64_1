package ld2;

/* loaded from: classes.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f297686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f297687e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f297688f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(String str, int i16, int i17) {
        super(0);
        this.f297686d = str;
        this.f297687e = i16;
        this.f297688f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        return "[" + this.f297686d + "] oldClickCnt:" + this.f297687e + "  newClickCnt:" + this.f297688f;
    }
}
