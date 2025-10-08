package xj2;

import com.tencent.mm.sdk.platformtools.e4;
import zd2.d5;

/* loaded from: classes3.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j2 f424123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(j2 j2Var) {
        super(0);
        this.f424123d = j2Var;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        Boolean boolValueOf = Boolean.valueOf(this.f424123d.f424155i);
        j2 j2Var = this.f424123d;
        synchronized (boolValueOf) {
            if (((d5) j2Var.f443727d.a(d5.class)).f443725g != null) {
                if (((e4) ((oh5.n) j2Var.f424156m).getValue()).e() && !j2Var.f424155i) {
                    ((e4) ((oh5.n) j2Var.f424156m).getValue()).c(1000L, 1000L);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                j2Var.f424154h.clear();
                ((e4) ((oh5.n) j2Var.f424156m).getValue()).d();
            }
        }
        return oh5.f0.f319900a;
    }
}
