package cl1;

import android.util.DisplayMetrics;
import android.view.WindowManager;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f24627d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar) {
        super(0);
        this.f24627d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f24627d.f24632a.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        return Integer.valueOf(Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels));
    }
}
