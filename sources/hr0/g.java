package hr0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import js0.g2;
import js0.m7;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xq0.z f264444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(xq0.z zVar) {
        super(0);
        this.f264444d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new g2(m7Var, null), 3, null);
        ((ShootComposingPluginLayout) this.f264444d).a1(true);
        return oh5.f0.f319900a;
    }
}
