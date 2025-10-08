package jc4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f279157d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var) {
        super(0);
        this.f279157d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("notice: configProvider is null  ");
        f0 f0Var = this.f279157d;
        sb6.append(f0Var.f279172i);
        sb6.append("  ");
        sb6.append(f0Var.f279170g);
        m2.e("MicroMsg.VideoCompositionRemuxPlugin", sb6.toString(), null);
        yi3.j.f437087a.o(2000);
        f0Var.e(2000);
        return oh5.f0.f319900a;
    }
}
