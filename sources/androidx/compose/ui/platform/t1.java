package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ComposeView f6420d;

    /* renamed from: e */
    public final /* synthetic */ int f6421e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(ComposeView composeView, int i16) {
        super(2);
        this.f6420d = composeView;
        this.f6421e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f6421e | 1;
        this.f6420d.a((j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
