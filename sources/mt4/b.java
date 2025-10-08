package mt4;

import android.content.Context;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f306897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f306898e;

    public b(String str, Context context) {
        this.f306897d = str;
        this.f306898e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        c.f(this.f306897d, this.f306898e);
    }
}
