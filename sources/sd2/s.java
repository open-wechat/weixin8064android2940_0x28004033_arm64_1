package sd2;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.w1;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f354904d;

    public s(t tVar) {
        this.f354904d = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        t tVar = this.f354904d;
        if (tVar.f354906b == 1) {
            tVar.getClass();
            boolean z16 = (w1.j() & 1073741824) == 0;
            m2.j("Finder.FinderLiveMiniWindowReporter", "getPlayDesktopSwitch " + z16, null);
            if (!z16) {
                tVar.getClass();
                m2.j("Finder.FinderLiveMiniWindowReporter", "skip report enter because user setting", null);
                return;
            }
        }
        tVar.b();
    }
}
