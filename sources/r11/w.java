package r11;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Set;

/* loaded from: classes8.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final BroadcastReceiver f341464a = new v(this);

    /* renamed from: b, reason: collision with root package name */
    public final Set f341465b = new t0.d(0);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f341466c;

    public w(f0 f0Var, k kVar) {
        this.f341466c = f0Var;
    }

    public void a(gt4.c cVar) {
        Set set = this.f341465b;
        if (((t0.d) set).add(cVar) && ((t0.d) set).f360044f == 1) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            a3.f181960a.registerReceiver(this.f341464a, intentFilter);
        }
    }

    public void b(gt4.c cVar) {
        Set set = this.f341465b;
        t0.d dVar = (t0.d) set;
        if (dVar.remove(cVar) && dVar.isEmpty()) {
            try {
                a3.f181960a.unregisterReceiver(this.f341464a);
            } catch (Exception unused) {
            } catch (Throwable th6) {
                ((t0.d) set).clear();
                throw th6;
            }
            ((t0.d) set).clear();
        }
    }
}
