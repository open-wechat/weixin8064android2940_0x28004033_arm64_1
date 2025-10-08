package pq;

import oh5.f0;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f329738d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(0);
        this.f329738d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f329738d;
        gVar.f329748c.animate().translationY(gVar.f329748c.getHeight()).withEndAction(new b(gVar)).setDuration(300L).start();
        return f0.f319900a;
    }
}
