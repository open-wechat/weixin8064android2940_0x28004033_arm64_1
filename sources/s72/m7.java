package s72;

import android.content.Context;

/* loaded from: classes.dex */
public final class m7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f353141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f353142e;

    public m7(String str, Context context) {
        this.f353141d = str;
        this.f353142e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f353141d;
        if (str != null) {
            ah0.v.V(new l7(this.f353142e, str));
        }
    }
}
