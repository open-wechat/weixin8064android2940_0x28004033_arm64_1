package k3;

import android.os.Handler;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f285880d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar) {
        super(1);
        this.f285880d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o it = (o) obj;
        kotlin.jvm.internal.o.g(it, "it");
        o oVar = this.f285880d;
        Handler handler = oVar.getHandler();
        final di5.a aVar = oVar.f285905s;
        handler.post(new Runnable() { // from class: k3.i$$a
            @Override // java.lang.Runnable
            public final void run() {
                di5.a tmp0 = aVar;
                kotlin.jvm.internal.o.g(tmp0, "$tmp0");
                tmp0.invoke();
            }
        });
        return oh5.f0.f319900a;
    }
}
