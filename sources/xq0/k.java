package xq0;

import android.view.View;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f426460d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(boolean z16) {
        super(1);
        this.f426460d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.setEnabled(this.f426460d);
        return oh5.f0.f319900a;
    }
}
