package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractComposeView f6248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h4 f6249e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l4.b f6250f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(AbstractComposeView abstractComposeView, h4 h4Var, l4.b bVar) {
        super(0);
        this.f6248d = abstractComposeView;
        this.f6249e = h4Var;
        this.f6250f = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        AbstractComposeView abstractComposeView = this.f6248d;
        abstractComposeView.removeOnAttachStateChangeListener(this.f6249e);
        l4.b listener = this.f6250f;
        kotlin.jvm.internal.o.g(listener, "listener");
        l4.a.b(abstractComposeView).f295633a.remove(listener);
        return oh5.f0.f319900a;
    }
}
