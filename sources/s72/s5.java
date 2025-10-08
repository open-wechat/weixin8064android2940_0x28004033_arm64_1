package s72;

import android.content.Context;

/* loaded from: classes.dex */
public final class s5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f353314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f353315e;

    public s5(String str, Context context) {
        this.f353314d = str;
        this.f353315e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f353314d;
        if (str != null) {
            ah0.v.V(new r5(this.f353315e, str));
        }
    }
}
