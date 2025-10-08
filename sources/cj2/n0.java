package cj2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(i1 i1Var) {
        super(1);
        this.f24155d = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e0 ret = (e0) obj;
        kotlin.jvm.internal.o.g(ret, "ret");
        m2.j(this.f24155d.f24096c, "[outSideDelayRunnable] preload result = " + ret, null);
        return oh5.f0.f319900a;
    }
}
