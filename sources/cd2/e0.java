package cd2;

import android.content.res.Resources;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import s00.u0;

/* loaded from: classes9.dex */
public final class e0 implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f22978a;

    public e0(i0 i0Var) {
        this.f22978a = i0Var;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Resources.NotFoundException {
        i0 i0Var = this.f22978a;
        i0Var.f22987d = i16;
        WeakReference weakReference = i0Var.f22988e;
        i0Var.t(weakReference != null ? (ImageView) weakReference.get() : null);
        i0Var.r(null, i16);
    }
}
