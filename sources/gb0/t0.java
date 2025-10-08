package gb0;

import android.content.Context;
import android.os.Looper;
import aw0.m2;
import java.util.HashMap;

@cv4.b
/* loaded from: classes10.dex */
public class t0 extends bv4.w implements hb0.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f237052d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f237053e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f237054f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f237055g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final hb0.s0 f237056h = new s0(this);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        m2.ya().b(this.f237056h, Looper.getMainLooper());
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.ya().y(this.f237056h);
    }
}
