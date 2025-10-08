package tl4;

import android.content.Context;

/* loaded from: classes10.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f365691d;

    /* renamed from: e */
    public final /* synthetic */ String f365692e;

    public p(s sVar, Context context, String str) {
        this.f365691d = context;
        this.f365692e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f365691d, this.f365692e, 0).show();
    }
}
