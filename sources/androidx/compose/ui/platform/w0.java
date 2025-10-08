package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f6474e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6475f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(AndroidComposeView androidComposeView, di5.p pVar, int i16) {
        super(2);
        this.f6473d = androidComposeView;
        this.f6474e = pVar;
        this.f6475f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f6475f | 1;
        a1.a(this.f6473d, this.f6474e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
