package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractComposeView f6283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l4 f6284e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(AbstractComposeView abstractComposeView, l4 l4Var) {
        super(0);
        this.f6283d = abstractComposeView;
        this.f6284e = l4Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f6283d.removeOnAttachStateChangeListener(this.f6284e);
        return oh5.f0.f319900a;
    }
}
