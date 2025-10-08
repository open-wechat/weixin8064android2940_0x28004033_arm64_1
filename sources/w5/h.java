package w5;

import android.content.Intent;

/* loaded from: classes11.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final k f388989d;

    /* renamed from: e */
    public final Intent f388990e;

    /* renamed from: f */
    public final int f388991f;

    public h(k kVar, Intent intent, int i16) {
        this.f388989d = kVar;
        this.f388990e = intent;
        this.f388991f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f388989d.a(this.f388990e, this.f388991f);
    }
}
