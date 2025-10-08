package af;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public abstract class r0 implements l61.l {

    /* renamed from: c, reason: collision with root package name */
    public static final l61.f f2830c = new o0();

    /* renamed from: d, reason: collision with root package name */
    public static WeakReference f2831d;

    /* renamed from: a, reason: collision with root package name */
    public final String f2832a = "MicroMsg.AppBrand.XWebVideoContainerChannel4AudioPlay#" + hashCode();

    /* renamed from: b, reason: collision with root package name */
    public final q f2833b;

    public r0(q qVar) {
        this.f2833b = qVar;
    }

    @Override // l61.l
    public void c(View view, Runnable runnable) {
        String str = this.f2832a;
        m2.j(str, "transferTo, view: " + view, null);
        if (runnable != null) {
            m2.j(str, "transferTo, run afterTransferToTask", null);
            runnable.run();
        }
    }

    @Override // l61.l
    public void d(View view, Runnable runnable) {
        String str = this.f2832a;
        m2.j(str, "transferFrom, view: " + view, null);
        if (runnable != null) {
            m2.j(str, "transferFrom, run afterTransferFromTask", null);
            runnable.run();
        }
    }
}
