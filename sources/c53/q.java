package c53;

import android.view.View;
import oh5.f0;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f19680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f19681e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(View view, s sVar) {
        super(0);
        this.f19680d = view;
        this.f19681e = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f19680d.postDelayed(new p(this.f19681e), 100L);
        return f0.f319900a;
    }
}
