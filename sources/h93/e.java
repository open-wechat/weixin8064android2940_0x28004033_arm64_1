package h93;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.multitask.ui.MultiTaskFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public MultiTaskFloatBallView f260161a;

    /* renamed from: b, reason: collision with root package name */
    public ViewGroup f260162b;

    /* renamed from: c, reason: collision with root package name */
    public int f260163c;

    public e(Context context) {
        o.g(context, "context");
        this.f260163c = 1;
        is4.a.k(context);
        MultiTaskFloatBallView multiTaskFloatBallView = new MultiTaskFloatBallView(context, null, 0, 6, null);
        this.f260161a = multiTaskFloatBallView;
        ((CopyOnWriteArraySet) multiTaskFloatBallView.f141700g).add(new d(this));
    }

    public final void a() {
        try {
            ViewGroup viewGroup = this.f260162b;
            if (viewGroup == null) {
                m2.e("MicroMsg.FloatBallContainer", "detachFromWindowInternal, window manager is null", null);
                return;
            }
            if (viewGroup != null) {
                viewGroup.removeView(this.f260161a);
            }
            m2.j("MicroMsg.FloatBallContainer", "detachFromWindowInternal, detach all views", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallContainer", e16, "detachFromWindowInternal exception", new Object[0]);
        }
    }
}
