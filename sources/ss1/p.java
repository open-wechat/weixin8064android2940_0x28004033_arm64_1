package ss1;

import android.content.Context;

/* loaded from: classes.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f358622e;

    public p(q qVar, Context context, String str) {
        this.f358621d = context;
        this.f358622e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        rs1.l.d(this.f358621d, this.f358622e, null);
    }
}
