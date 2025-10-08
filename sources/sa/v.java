package sa;

import android.content.Intent;

/* loaded from: classes11.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f354203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f354204e;

    public v(u uVar, Intent intent) {
        this.f354204e = uVar;
        this.f354203d = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new StringBuilder(String.valueOf(this.f354203d.getAction()).length() + 61);
        this.f354204e.a();
    }
}
