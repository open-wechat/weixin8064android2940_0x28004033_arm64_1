package c43;

import android.graphics.Rect;
import kotlin.jvm.internal.o;
import lk0.a0;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f19521d;

    public e(g gVar) {
        this.f19521d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f19521d;
        Rect rect = gVar.f19535s;
        if (o.b(rect, gVar.f19534r)) {
            return;
        }
        gVar.getClass();
        ((a0) gVar.f19523d).l(gVar.f19532p, gVar, rect.left, rect.top, rect.width(), rect.height());
        gVar.f19534r = rect;
    }
}
