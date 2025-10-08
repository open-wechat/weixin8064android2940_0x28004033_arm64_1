package sk4;

import android.app.Activity;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f357055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f357056e;

    public c(e eVar, Activity activity) {
        this.f357056e = eVar;
        this.f357055d = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewGroup viewGroup = (ViewGroup) this.f357055d.getWindow().getDecorView();
        viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() & (-5895));
        this.f357056e.f357069k = true;
    }
}
