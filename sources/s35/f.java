package s35;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.x3;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class f extends MutableContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f351692c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f351693a;

    /* renamed from: b, reason: collision with root package name */
    public e f351694b;

    public f(MutableContextWrapper mutableContextWrapper) {
        super(mutableContextWrapper);
        this.f351693a = true;
    }

    @Override // android.content.MutableContextWrapper
    public void setBaseContext(Context context) {
        if (!this.f351693a) {
            super.setBaseContext(context);
            return;
        }
        if (context == getBaseContext()) {
            return;
        }
        ((MutableContextWrapper) getBaseContext()).setBaseContext(context);
        e eVar = this.f351694b;
        if (eVar != null) {
            c cVar = (c) eVar;
            cVar.getClass();
            Looper mainLooper = Looper.getMainLooper();
            Looper looperMyLooper = Looper.myLooper();
            h hVar = cVar.f351689a;
            if (mainLooper == looperMyLooper) {
                ((b) hVar.f351699d).run();
                return;
            }
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.b(hVar)) {
                hVar.post(hVar.f351699d);
            } else {
                x3.h(hVar.f351699d);
            }
        }
    }
}
