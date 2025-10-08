package c43;

import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import j23.n;
import kotlin.jvm.internal.o;
import lk0.a0;

/* loaded from: classes8.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f19517d;

    public b(g gVar) {
        this.f19517d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f19517d;
        if (o.b(gVar.f19535s, gVar.f19534r)) {
            return;
        }
        m2.j("MBExternalViewStub", "layoutChecker trigger layout", null);
        n nVar = gVar.f19523d;
        int i16 = gVar.f19532p;
        Rect rect = gVar.f19535s;
        ((a0) nVar).l(i16, gVar, rect.left, rect.top, rect.width(), gVar.f19535s.height());
        gVar.f19534r = gVar.f19535s;
    }
}
