package kj0;

import android.view.View;
import android.view.animation.Animation;
import kotlin.jvm.internal.q;
import mj0.n;
import oh5.f0;

/* loaded from: classes2.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f290507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f290508e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, n nVar) {
        super(0);
        this.f290507d = gVar;
        this.f290508e = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewB;
        g gVar = this.f290507d;
        gVar.f290509a.setDuration(320L);
        n nVar = gVar.f290510b;
        if (nVar == null) {
            nVar = this.f290508e;
        }
        e eVar = new e(nVar);
        Animation animation = gVar.f290509a;
        animation.setAnimationListener(eVar);
        if (nVar != null && (viewB = nVar.b()) != null) {
            viewB.startAnimation(animation);
        }
        return f0.f319900a;
    }
}
