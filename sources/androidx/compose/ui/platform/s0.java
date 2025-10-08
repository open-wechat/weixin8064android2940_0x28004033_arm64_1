package androidx.compose.ui.platform;

import android.content.res.Configuration;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f6411d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(j1.u2 u2Var) {
        super(1);
        this.f6411d = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Configuration it = (Configuration) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f6411d.setValue(it);
        return oh5.f0.f319900a;
    }
}
