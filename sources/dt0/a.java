package dt0;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import j1.p4;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a implements Drawable.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f215932d;

    public a(c cVar) {
        this.f215932d = cVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable d16) {
        o.g(d16, "d");
        c cVar = this.f215932d;
        int iIntValue = ((Number) ((p4) cVar.f215935m).getValue()).intValue() + 1;
        ((p4) cVar.f215935m).setValue(Integer.valueOf(iIntValue));
        long jA = e.a(cVar.f215934i);
        ((p4) cVar.f215936n).setValue(new z1.k(jA));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable d16, Runnable what, long j16) {
        o.g(d16, "d");
        o.g(what, "what");
        ((Handler) e.f215940a.getValue()).postAtTime(what, j16);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable d16, Runnable what) {
        o.g(d16, "d");
        o.g(what, "what");
        ((Handler) e.f215940a.getValue()).removeCallbacks(what);
    }
}
