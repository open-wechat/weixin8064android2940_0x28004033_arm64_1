package mr4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class a implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f306406d;

    public a(b bVar) {
        this.f306406d = bVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        b.c(this.f306406d, "layoutChangeListener", System.currentTimeMillis(), view, false, 8, null);
        m2.j("MicroMsg.BaseRedDotExposureMonitorLogic", "layoutChangeListener viewHC = " + view.hashCode(), null);
    }
}
