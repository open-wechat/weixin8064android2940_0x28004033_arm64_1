package nb1;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.platform.window.activity.r0;

/* loaded from: classes8.dex */
public class a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f309604a;

    public a(b bVar) {
        this.f309604a = bVar;
    }

    @Override // nb1.i
    public ViewGroup a(View view) {
        g gVar = this.f309604a.f309606b;
        Activity activityR = gVar instanceof r0 ? ((r0) gVar).r() : null;
        return activityR == null ? (ViewGroup) view.getRootView() : (ViewGroup) activityR.getWindow().getDecorView();
    }
}
