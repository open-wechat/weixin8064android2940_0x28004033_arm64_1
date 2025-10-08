package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f426219d;

    /* renamed from: e, reason: collision with root package name */
    public Object f426220e;

    /* renamed from: f, reason: collision with root package name */
    public Object f426221f;

    /* renamed from: g, reason: collision with root package name */
    public Object f426222g;

    /* renamed from: h, reason: collision with root package name */
    public int f426223h;

    /* renamed from: i, reason: collision with root package name */
    public long f426224i;

    /* renamed from: m, reason: collision with root package name */
    public long f426225m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f426226n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426227o;

    /* renamed from: p, reason: collision with root package name */
    public int f426228p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(continuation);
        this.f426227o = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426226n = obj;
        this.f426228p |= Integer.MIN_VALUE;
        return ShootComposingPluginLayout.C(this.f426227o, null, 0, 0L, null, this);
    }
}
