package b8;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import j1.p4;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a implements Drawable.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f13007d;

    public a(c cVar) {
        this.f13007d = cVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable d16) {
        o.g(d16, "d");
        c cVar = this.f13007d;
        int iIntValue = ((Number) ((p4) cVar.f13010m).getValue()).intValue() + 1;
        ((p4) cVar.f13010m).setValue(Integer.valueOf(iIntValue));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable d16, Runnable what, long j16) {
        o.g(d16, "d");
        o.g(what, "what");
        ((Handler) e.f13013a.getValue()).postAtTime(what, j16);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable d16, Runnable what) {
        o.g(d16, "d");
        o.g(what, "what");
        ((Handler) e.f13013a.getValue()).removeCallbacks(what);
    }
}
