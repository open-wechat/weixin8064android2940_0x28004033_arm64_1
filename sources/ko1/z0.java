package ko1;

import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import com.tencent.wcdb.support.CancellationSignal;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes10.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f292569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanCacheNewUI f292570e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f292571f;

    public z0(CancellationSignal cancellationSignal, CleanCacheNewUI cleanCacheNewUI, View view) {
        this.f292569d = cancellationSignal;
        this.f292570e = cleanCacheNewUI;
        this.f292571f = view;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        io1.n nVarB = io1.v.b(this.f292569d);
        if (this.f292569d.isCanceled()) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new y0(this.f292570e, nVarB, this.f292571f));
    }
}
