package eg5;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f221256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f221257e;

    public j0(Context context, HashMap map) {
        this.f221256d = context;
        this.f221257e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0.b(this.f221256d, this.f221257e);
    }
}
