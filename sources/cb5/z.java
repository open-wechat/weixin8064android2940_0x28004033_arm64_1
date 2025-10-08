package cb5;

/* loaded from: classes5.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f22002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa5.l f22003f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f22004g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f22005h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f22006i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(boolean z16, int i16, wa5.l lVar, boolean z17, boolean z18, boolean z19) {
        super(0);
        this.f22001d = z16;
        this.f22002e = i16;
        this.f22003f = lVar;
        this.f22004g = z17;
        this.f22005h = z18;
        this.f22006i = z19;
    }

    @Override // di5.a
    public Object invoke() {
        return "ZoomableEngine. onGesture. longPressExecuted=" + this.f22001d + ", pointCount=" + this.f22002e + ", doubleTapPressPoint=" + this.f22003f + ", supportOneFingerScale=" + this.f22004g + ", supportTwoFingerScale=" + this.f22005h + ", supportDrag=" + this.f22006i;
    }
}
