package p0;

import android.os.IBinder;
import androidx.browser.customtabs.CustomTabsService;
import java.util.NoSuchElementException;
import t0.n;

/* loaded from: classes11.dex */
public class a implements IBinder.DeathRecipient {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f323551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f323552e;

    public a(b bVar, c cVar) {
        this.f323552e = bVar;
        this.f323551d = cVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        CustomTabsService customTabsService = this.f323552e.f323553d;
        c cVar = this.f323551d;
        customTabsService.getClass();
        try {
            synchronized (customTabsService.f5624d) {
                IBinder iBinderAsBinder = cVar.f323554a.asBinder();
                iBinderAsBinder.unlinkToDeath((IBinder.DeathRecipient) ((n) customTabsService.f5624d).getOrDefault(iBinderAsBinder, null), 0);
                ((n) customTabsService.f5624d).remove(iBinderAsBinder);
            }
        } catch (NoSuchElementException unused) {
        }
    }
}
