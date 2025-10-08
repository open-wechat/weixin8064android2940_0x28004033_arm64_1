package sk4;

import android.app.Activity;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f357057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f357058e;

    public d(e eVar, Activity activity) {
        this.f357058e = eVar;
        this.f357057d = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f357058e.f357069k = false;
        ((ViewGroup) this.f357057d.getWindow().getDecorView()).setSystemUiVisibility(5894);
    }
}
