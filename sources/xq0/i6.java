package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f426423d;

    /* renamed from: e, reason: collision with root package name */
    public Object f426424e;

    /* renamed from: f, reason: collision with root package name */
    public Object f426425f;

    /* renamed from: g, reason: collision with root package name */
    public Object f426426g;

    /* renamed from: h, reason: collision with root package name */
    public Object f426427h;

    /* renamed from: i, reason: collision with root package name */
    public Object f426428i;

    /* renamed from: m, reason: collision with root package name */
    public Object f426429m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f426430n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f426431o;

    /* renamed from: p, reason: collision with root package name */
    public int f426432p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f426433q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426434r;

    /* renamed from: s, reason: collision with root package name */
    public int f426435s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(continuation);
        this.f426434r = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426433q = obj;
        this.f426435s |= Integer.MIN_VALUE;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426434r;
        int i16 = ShootComposingPluginLayout.T1;
        return shootComposingPluginLayout.C0(null, false, null, null, null, null, false, null, this);
    }
}
