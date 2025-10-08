package ge2;

/* loaded from: classes3.dex */
public final class r implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public int f237771d;

    /* renamed from: e, reason: collision with root package name */
    public String f237772e;

    /* renamed from: f, reason: collision with root package name */
    public int f237773f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f237774g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f237775h;

    public r(int i16, String text, int i17, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f237771d = i16;
        this.f237772e = text;
        this.f237773f = i17;
        this.f237774g = z16;
        this.f237775h = z17;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public /* synthetic */ r(int i16, String str, int i17, boolean z16, boolean z17, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, str, i17, (i18 & 8) != 0 ? false : z16, (i18 & 16) != 0 ? false : z17);
    }
}
